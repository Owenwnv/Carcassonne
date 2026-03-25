-- Module GameModel : modèle du jeu Carcassonne et moteur de règles
-- Définit les types de base (Tuile, Bord, Segment, Terrain, GameState...)
-- et implémente l'ensemble des règles du jeu :
--   - parsing des tuiles depuis la nomenclature du protocole (ex: "C-frf0-f0rf-C")
--   - placement et rotation des tuiles (fitsAt, legalMoves, placeTile)
--   - détection des structures connectées par BFS (construireStructures)
--   - scoring des villes, routes et abbayes (scoreStructure, scoreAbbaye)
--   - gestion des meeples et attribution des points par joueur (evaluerStructures)

module GameModel where
import Data.List (nub)
import qualified Data.Map as Map
import Data.Char (isDigit, digitToInt)
import Data.Set (Set)
import qualified Data.Set as Set

type SegId = Int

data Terrain = Ville | VilleBlason | Route  | Pre
                deriving (Show, Eq)

data Centre = Abbaye
                deriving (Show, Eq)


data Segment = Segment
    { terrain :: Terrain
    , segId   :: SegId
    } deriving (Show, Eq)

data Bord = BordSimple Segment | BordTraverse Segment Segment Segment  
    deriving (Show, Eq)

data Tuile = Tuile
    { nord  :: Bord
    , est   :: Bord
    , sud   :: Bord
    , ouest :: Bord
    , centre :: Maybe Centre
    } deriving (Show, Eq)

type Coordonnee = (Int, Int)
type Board = Map.Map Coordonnee Tuile

type PlayerId = String

type Meeple = (PlayerId, Coordonnee, SegId)

data GameState = GameState
    { board       :: Board
    , deck        :: [Tuile]
    , players     :: [PlayerId]
    , turnIndex   :: Int
    , meeples :: [Meeple]
    } deriving (Show)

data Structure = Structure
    { sType     :: Terrain
    , sCases    :: [(Coordonnee, SegId)]
    , sComplete :: Bool
    , sBlasons  :: Int
    } deriving (Show)

initGame :: [Tuile] -> [PlayerId] -> GameState
initGame tuiles joueurs = GameState
    { board = Map.empty
    , deck = tuiles
    , players = joueurs
    , turnIndex = 0
    , meeples = []
    }

-- fonction qui calcule le tour suivant
nextTurn :: GameState -> GameState
nextTurn state = state 
    { turnIndex = (turnIndex state + 1) `mod` length (players state)
    }

placeTile :: GameState -> Tuile -> Coordonnee -> Maybe GameState
placeTile gs t c 
    | fitsAt (board gs) t c = 
        let gs' = gs { board = Map.insert c t (board gs)
                     , deck  = filter (/= t) (deck gs) }
        in Just (nextTurn gs')
    | otherwise = Nothing

rotate :: Tuile -> Tuile
rotate (Tuile n e s o c ) = (Tuile o n e s c) 

charToTerrain :: Char -> Maybe Terrain
charToTerrain 'c' = Just Ville
charToTerrain 'C' = Just VilleBlason
charToTerrain 'r' = Just Route
charToTerrain 'f' = Just Pre
charToTerrain _ = Nothing

parseTile :: String -> Maybe Tuile
parseTile cs =
    let (tile, hasAbbaye) = stripAbbaye cs
        bords             = splitBords tile
    in case bords of
        [n, e, s, o] -> do
            bn <- parseBord n
            be <- parseBord e
            bs <- parseBord s
            bo <- parseBord o
            return (Tuile bn be bs bo hasAbbaye)
        _ -> Nothing

stripAbbaye :: String -> (String, Maybe Centre)
stripAbbaye str = case reverse str of
                    ('A':':':rest) -> (reverse rest, Just Abbaye)
                    _              -> (str, Nothing)

splitBords :: String -> [String] -- a corriger, utiliser une fonction aux
splitBords "" = []
splitBords s  = let (mot, reste) = break (== '-') s
                in mot : case reste of
                    []     -> []
                    (_:rs) -> splitBords rs

parseBord :: String -> Maybe Bord
parseBord s = case parseTraverse s of
                Just b  -> Just b
                Nothing -> parseSimple s

parseSimple :: String -> Maybe Bord
parseSimple s = do
            (t, _, segid) <- parseZone s
            return (BordSimple (Segment t segid))

parseTraverse :: String -> Maybe Bord
parseTraverse s = do
            (t1, reste1, id1) <- parseZone s
            (voie,  reste2)   <- parseVoie reste1
            (t2, _, id2)      <- parseZone reste2
            return (BordTraverse (Segment t1 id1) (Segment voie 0) (Segment t2 id2))

parseZone :: String -> Maybe (Terrain, String, SegId)
parseZone [] = Nothing
parseZone (c:cs) = case charToTerrain c of
    Nothing -> Nothing
    Just t  -> case cs of
        (d:reste) | isDigit d -> Just (t, reste, digitToInt d)
        _                     -> Just (t, cs, 0)


parseVoie :: String -> Maybe (Terrain, String)
parseVoie ('r':cs) = Just (Route, cs)
parseVoie ('s':cs) = Just (Route, cs) -- pour une riviere
parseVoie _        = Nothing


-- rajouter une fonction pour avoir qu'un seul side ou plusieurs ?

terrainCompatible :: Terrain -> Terrain -> Bool
terrainCompatible Ville Ville = True
terrainCompatible Ville VilleBlason = True
terrainCompatible Ville _ = False
terrainCompatible VilleBlason VilleBlason = True
terrainCompatible VilleBlason Ville = True
terrainCompatible VilleBlason _ = False
terrainCompatible Route Route = True
terrainCompatible Route _ = False
terrainCompatible Pre Pre = True
terrainCompatible Pre _ = False

terrainBord :: Bord -> Terrain
terrainBord (BordSimple s) = terrain s
terrainBord (BordTraverse _ t _) = terrain t

compatibleBord :: Bord -> Bord -> Bool
compatibleBord b1 b2 = terrainCompatible (terrainBord b1) (terrainBord b2)


-- regarde si on peut placer une tuile a une coordonnee dans le board
-- si le board est vide, le premier coup est toujours valide
fitsAt :: Board -> Tuile -> Coordonnee -> Bool
fitsAt board t@(Tuile n e s o _) c@(x,y) = if Map.null board then True else case Map.member c board of
                                            True -> False
                                            False -> case Map.member (x, y-1) board || Map.member (x+1, y) board || Map.member (x, y+1) board || Map.member (x-1, y) board of
                                                        False -> False
                                                        True -> check (x, y-1) 0 board && check (x+1, y) 1 board && check (x, y+1) 2 board && check (x-1, y) 3 board
    where
            check p@(c1,c2) k plateau = case Map.lookup p plateau of
                                            Just (Tuile n1 e1 s1 o1 _) -> case k of
                                                                        0 -> compatibleBord n s1
                                                                        1 -> compatibleBord e o1
                                                                        2 -> compatibleBord s n1
                                                                        3 -> compatibleBord o e1
                                                                        _ -> False
                                            Nothing -> True


voisins :: Coordonnee -> [Coordonnee]
voisins (x,y) = [(x,y-1), (x+1,y), (x,y+1), (x-1,y)]

voisinsVide :: Coordonnee -> Board -> [Coordonnee]
voisinsVide (x,y) board = filter (\e -> Map.notMember e board) (voisins (x,y))

getEmptyLocations :: Board -> [Coordonnee]
getEmptyLocations board = if Map.null board then [(0,0)] else  nub (Map.foldrWithKey f [] board)
    where
        f c@(x,y) t acc = acc ++ (voisinsVide c board)      


getPlayableLocations :: Board -> Tuile -> [Coordonnee]
getPlayableLocations board t = aux t (getEmptyLocations board)
    where
        aux t1 [] = []
        aux t1 (c:cs) | fitsAt board t1 c || fitsAt board (rotate t1) c || fitsAt board (rotate (rotate t1)) c || fitsAt board (rotate (rotate (rotate t1))) c = c : aux t1 cs -- ici on ne fait pas la dernière rotation pour le centre
                                             | otherwise = aux t1 cs

testerRotation :: Board -> Tuile -> Coordonnee -> [(Coordonnee, Tuile)] -- on teste tte les rotation d'une tuile pour savoir si on peut la placer a cet coordonnee
testerRotation board t c = [ (c, t1) | t1 <- take 4 (iterate rotate t), fitsAt board t1 c ]

legalMoves :: Board -> Tuile -> [(Coordonnee,Tuile)] -- fait une liste de tuple avc la bonne rotation de tuile correspondant a la bonne coordoonnee
legalMoves board t = nub $ concatMap (testerRotation board t) (getPlayableLocations board t) -- on ajoute nub pour éviter les doublons

-- Debut partie scoring

-- Direction : 0=nord, 1=est, 2=sud, 3=ouest
getBord :: Tuile -> Int -> Bord
getBord t 0 = nord t
getBord t 1 = est t
getBord t 2 = sud t
getBord t 3 = ouest t
getBord _ _ = error "getBord: direction invalide"

segsDuBord :: Bord -> [SegId]
segsDuBord (BordSimple s)       = [segId s]
segsDuBord (BordTraverse s1 _ s2) = [segId s1, segId s2]

segmentsConnectes :: Tuile -> Tuile -> Int -> [(SegId, SegId)]
segmentsConnectes tA tB direction =
    let bordA = getBord tA direction
        bordB = getBord tB ((direction + 2) `mod` 4) 
        segsA = segsDuBord bordA
        segsB = reverse (segsDuBord bordB) 
    in zip segsA segsB

-- Tous les segments d'une tuile avec leur terrain et segId
segmentsLocaux :: Tuile -> [(SegId, Terrain)]
segmentsLocaux t = nub $ concatMap segsDeBord [nord t, est t, sud t, ouest t]
    where
        segsDeBord (BordSimple s)         = [(segId s, terrain s)]
        segsDeBord (BordTraverse s1 v s2) = [(segId s1, terrain s1), (segId v, terrain v), (segId s2, terrain s2)]


-- Point de départ : tous les (Coordonnee, SegId) du board
tousLesSegments :: Board -> [(Coordonnee, SegId, Terrain)]
tousLesSegments board = concatMap f (Map.toList board)
    where
        f (coord, tuile) = map (\(sid, t) -> (coord, sid, t)) (segmentsLocaux tuile)


-- Un bord est ouvert si la case voisine dans cette direction est vide
estOuvert :: Board -> Coordonnee -> Int -> Bool
estOuvert board (x,y) 0 = Map.notMember (x, y-1) board
estOuvert board (x,y) 1 = Map.notMember (x+1, y) board
estOuvert board (x,y) 2 = Map.notMember (x, y+1) board
estOuvert board (x,y) 3 = Map.notMember (x-1, y) board
estOuvert _ _ _          = False


construireStructures :: Board -> [Structure]
construireStructures board = go (tousLesSegments board) Set.empty []
    where
        go [] _ acc = acc
        go ((coord, sid, t):reste) visite acc
            | Set.member (coord, sid) visite = go reste visite acc
            | t == Pre = go reste (Set.insert (coord, sid) visite) acc  
            | otherwise =
                let (cases, visite', complet, blasons) = bfsStructure board (coord, sid) visite
                    structure = Structure t cases complet blasons
                in go reste visite' (structure : acc)


voisinsConnectes :: Board -> Coordonnee -> SegId -> [(Coordonnee, SegId)]
voisinsConnectes board coord@(x,y) sid = concatMap check [0..3]
    where
        voisin 0 = (x, y+1)
        voisin 1 = (x+1, y)
        voisin 2 = (x, y-1)
        voisin 3 = (x-1, y)
        voisin _ = coord
        check k =
            let tuile   = board Map.! coord
                vcoord  = voisin k
            in case Map.lookup vcoord board of
                Nothing -> []
                Just tvoisin ->
                    let paires = segmentsConnectes tuile tvoisin k
                    in [ (vcoord, sid2) | (sid1, sid2) <- paires, sid1 == sid ]


-- parcours en largeur depuis un segment de départ, retourne tous les segments connectés
bfsStructure :: Board -> (Coordonnee, SegId) -> Set (Coordonnee, SegId) -> ([(Coordonnee, SegId)], Set (Coordonnee, SegId), Bool, Int)
bfsStructure board depart visite = go [depart] visite [] True 0
    where
        go [] vis acc complet blasons = (acc, vis, complet, blasons)
        go ((coord, sid):queue) vis acc complet blasons
            | Set.member (coord, sid) vis = go queue vis acc complet blasons
            | otherwise =
                let vis'    = Set.insert (coord, sid) vis
                    tuile   = board Map.! coord
                    terrain_ = lookup sid (segmentsLocaux tuile)
                    -- voisins connectés sur la même tuile (même segId sur d'autres bords)
                    memesTuile = [(coord, sid) | (sid', _) <- segmentsLocaux tuile, sid' == sid]
                    -- voisins sur les tuiles adjacentes
                    voisinsAdj = voisinsConnectes board coord sid
                    nouveaux   = filter (\s -> Set.notMember s vis') (memesTuile ++ voisinsAdj)
                    -- est-ce que ce bord est ouvert (pas de voisin) ?
                    ouvert     = any (estOuvert board coord) [0..3]
                    blasons'   = case terrain_ of
                                    Just VilleBlason -> blasons + 1
                                    _                -> blasons
                in go (queue ++ nouveaux) vis' ((coord, sid) : acc) (complet && not ouvert) blasons'


scoreStructure :: Structure -> Bool -> Int
scoreStructure s finDePartie = case sType s of
    Ville ->
        let mult = if sComplete s then 2 else if finDePartie then 1 else 0
            nbTuiles = length (nub (map fst (sCases s)))
        in (nbTuiles + sBlasons s) * mult
    Route ->
        if sComplete s || finDePartie
        then length (nub (map fst (sCases s)))
        else 0
    Pre -> 0  
    _ -> 0


scoreAbbaye :: Board -> Coordonnee -> Int
scoreAbbaye board (x, y) =
    let voisinsAutour = [(x+dx, y+dy) | dx <- [-1..1], dy <- [-1..1], (dx,dy) /= (0,0)]
        nbVoisins = length (filter (`Map.member` board) voisinsAutour)
    in 1 + nbVoisins


scorerBoard :: Board -> Bool -> Int
scorerBoard board finDePartie =
    let structures = construireStructures board
        scoreStruct = sum (map (\s -> scoreStructure s finDePartie) structures)
        abbayes = [ c | (c, t) <- Map.toList board, centre t == Just Abbaye ]
        scoreAbb = sum (map (scoreAbbaye board) abbayes)
    in scoreStruct + scoreAbb


structuresCompletees :: Board -> [Structure]
structuresCompletees board = filter sComplete (construireStructures board)


canPlaceMeeple :: Board -> [Meeple] -> Coordonnee -> SegId -> Bool
canPlaceMeeple board meeples coord sid =
    let structures = construireStructures board
        structureDuSeg = filter (\s -> (coord, sid) `elem` sCases s) structures
    in all (\s -> not (any (meepleDansStructure s) meeples)) structureDuSeg
    where
        meepleDansStructure s (_, c, seg) = (c, seg) `elem` sCases s


placeMeeple :: GameState -> PlayerId -> Coordonnee -> SegId -> Maybe GameState
placeMeeple gs pid coord sid
    | canPlaceMeeple (board gs) (meeples gs) coord sid = Just gs { meeples = (pid, coord, sid) : meeples gs }
    | otherwise = Nothing


joueursMajoritaires :: [Meeple] -> [(Coordonnee, SegId)] -> [PlayerId]
joueursMajoritaires meeples cases =
    let meeplesDS = [(pid, c, sid) | (pid, c, sid) <- meeples, (c, sid) `elem` cases]
        joueurs   = nub (map (\(pid,_,_) -> pid) meeplesDS)
        compte p  = length (filter (\(pid,_,_) -> pid == p) meeplesDS)
        comptes   = map (\p -> (p, compte p)) joueurs
        maxCount  = maximum (map snd comptes)
    in if null comptes then []
       else [p | (p, n) <- comptes, n == maxCount]


evaluerStructures :: GameState -> Bool -> (GameState, Map.Map PlayerId Int)
evaluerStructures gs finDePartie =
    let structures     = if finDePartie
                            then construireStructures (board gs)
                            else structuresCompletees (board gs)
        scoresInit     = Map.fromList [(p, 0) | p <- players gs]
        (gs', scores') = foldr evalUne (gs, scoresInit) structures
    in evaluerAbbayes gs' scores' finDePartie
    where
        evalUne s (gameState, scores) =
            let cases           = sCases s
                gagnants        = joueursMajoritaires (meeples gameState) cases
                points          = scoreStructure s finDePartie
                scores'         = foldr (\p acc -> Map.insertWith (+) p points acc) scores gagnants
                meeplesARetirer = [(pid, c, sid) | (pid, c, sid) <- meeples gameState, (c, sid) `elem` cases]
                nouveauxMeeples = filter (`notElem` meeplesARetirer) (meeples gameState)
                gameState'      = gameState { meeples = nouveauxMeeples }
            in (gameState', scores')


evaluerAbbayes :: GameState -> Map.Map PlayerId Int -> Bool -> (GameState, Map.Map PlayerId Int)
evaluerAbbayes gs scores finDePartie =
    let abbayes = [ (c, pid)
                  | (pid, c, sid) <- meeples gs
                  , Just tuile <- [Map.lookup c (board gs)]
                  , centre tuile == Just Abbaye
                  , sid == -1
                  ]
        evalAbbaye (coord, pid) (gameState, sc) =
            let points          = scoreAbbaye (board gameState) coord
                complet         = points == 9
                doitEvaluer     = complet || finDePartie
                sc'             = if doitEvaluer
                                    then Map.insertWith (+) pid points sc
                                    else sc
                nouveauxMeeples = if doitEvaluer
                                    then filter (\(p,c,_) -> not (p == pid && c == coord)) (meeples gameState)
                                    else meeples gameState
                gameState'      = gameState { meeples = nouveauxMeeples }
            in (gameState', sc')
    in foldr evalAbbaye (gs, scores) abbayes