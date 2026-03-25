-- Module Referee : arbitre du jeu Carcassonne
-- Se connecte au réflecteur via WebSocket et supervise le déroulement d'une partie.
-- Écoute les messages du protocole (OFFERS, PLACES, CLOSES...) et y répond :
--   - valide les placements de tuiles et de meeples via GameModel
--   - émet SCORES pour attribuer les points après chaque structure complétée
--   - émet BLAMES pour signaler un placement illégal
--   - déclenche l'évaluation finale en fin de partie

module Main where

import GameModel
import Network.WebSockets
import Data.IORef
import qualified Data.Map as Map
import qualified Network.WebSockets as WS
import Data.Text (unpack, pack)


data GameMessage
    = Offers String String        -- tuile joueur
    | Places String String Int Int String  -- src tuile x y meeple
    | Closes
    | Elects String String        -- id role
    | Unknown
    deriving (Show)

loop :: Connection -> IORef GameState -> Int -> IO ()
loop conn ref rang = do
    msg <- unpack <$> WS.receiveData conn
    case parseMessage (words msg) of
        Just (Offers tuile joueur)      -> handleOffers conn ref tuile joueur rang
        Just (Places src tuile x y mee) -> handlePlaces conn ref src tuile x y mee rang
        Just Closes                     -> handleFin conn ref
        Just (Elects id' "player")       -> do  
            modifyIORef ref (\gs -> gs { players = players gs ++ [id'] })
            loop conn ref (rang+1)
        _                               -> loop conn ref (rang+1)

main :: IO ()
main = WS.runClient "localhost" 3000 "/" $ \conn -> do
    ref <- newIORef (initGame [] [])
    WS.sendTextData conn (pack "referee ENTERS")
    loop conn ref 1 -- pas 0 car c reflecteur le tt premier msg


sendBlame :: Connection -> Int -> String -> IO ()
sendBlame conn rang raison = sendTextData conn (pack $ "referee BLAMES " <> show rang <> " " <> raison)


sendScores :: Connection -> Map.Map PlayerId Int -> IO ()
sendScores conn scores = mapM_ send (Map.toList scores)
    where send (pid, pts) = sendTextData conn (pack $ "referee SCORES " <> pid <> " " <> show pts)

-- tourne en continue et ne s'arrete pas
handlePlaces :: Connection -> IORef GameState -> String -> String -> Int -> Int -> String -> Int -> IO ()
handlePlaces conn ref src tileStr x y meeple rang = do
    gs <- readIORef ref
    case parseTile tileStr of
        Nothing -> do
            sendBlame conn rang "invalid-tile"
            loop conn ref (rang+1)
        Just t  -> case placeTile gs t (x, y) of
            Nothing  -> do
                sendBlame conn rang "illegal-position"
                loop conn ref (rang+1)
            Just gs' -> do
                let gs'' = if meeple == "none" then Just gs'
                           else do
                               sid <- parseSid meeple
                               placeMeeple gs' src (x,y) sid
                case gs'' of
                    Nothing  -> do 
                        sendBlame conn rang "illegal-meeple"
                        loop conn ref (rang+1)
                    Just gs3 -> do
                        writeIORef ref gs3
                        let (gs4, scores) = evaluerStructures gs3 False
                        writeIORef ref gs4
                        sendScores conn scores
                        case deck gs4 of
                            [] -> handleFin conn ref
                            (t:ts) -> do
                                modifyIORef ref (\g -> g { deck = ts })
                                let joueur = if null (players gs4) then "java-bot" 
                                             else players gs4 !! (turnIndex gs4)
                                WS.sendTextData conn (pack $ "referee OFFERS " <> tileToCode t <> " " <> joueur)
                                loop conn ref (rang+1)


handleFin :: Connection -> IORef GameState -> IO ()
handleFin conn ref = do
    gs <- readIORef ref
    let (_, scores) = evaluerStructures gs True
    sendScores conn scores
    WS.sendClose conn (pack "fin de partie")


splitCoord :: String -> Maybe (Int, Int)
splitCoord s = case break (== ':') s of
    (xs, ':':ys) -> Just (read xs, read ys)
    _            -> Nothing


parseSid :: String -> Maybe SegId
parseSid "none" = Nothing
parseSid s      = case reads s of
    [(n, "")] -> Just n
    _         -> Nothing


parseMessage :: [String] -> Maybe GameMessage
parseMessage (_:kw:params) = case kw of
    "OFFERS" -> case params of
        (tuile:joueur:_) -> Just (Offers tuile joueur)
        _                -> Nothing
    "PLACES" -> case params of
        (tuile:coord:meeple:_) -> case splitCoord coord of
            Just (x, y) -> Just (Places "" tuile x y meeple)
            Nothing     -> Nothing
        _                -> Nothing
    "CLOSES" -> Just Closes
    "ELECTS" -> case params of
        (id':role:_) -> Just (Elects id' role)
        _            -> Nothing
    _ -> Just Unknown
parseMessage _ = Nothing


-- le referee annonce juste la tuile, le joueur Java répond avec PLACES
handleOffers :: WS.Connection -> IORef GameState -> String -> String -> Int -> IO ()
handleOffers conn ref tuile joueur rang = do
    WS.sendTextData conn (pack $ "referee OFFERS " <> tuile <> " " <> joueur)
    loop conn ref (rang+1)


tileToCode :: Tuile -> String
tileToCode (Tuile n e s o c) = 
    bordToCode n <> "-" <> bordToCode e <> "-" <> bordToCode s <> "-" <> bordToCode o
    <> case c of
        Just Abbaye -> ":A"
        Nothing     -> ""


bordToCode :: Bord -> String
bordToCode (BordSimple s) = terrainToChar (terrain s) : show (segId s)
bordToCode (BordTraverse s1 _ s2) = 
    terrainToChar (terrain s1) : show (segId s1) 
    <> "r" 
    <> terrainToChar (terrain s2) : show (segId s2)


terrainToChar :: Terrain -> Char
terrainToChar Ville      = 'c'
terrainToChar VilleBlason = 'C'
terrainToChar Route      = 'r'
terrainToChar Pre        = 'f'