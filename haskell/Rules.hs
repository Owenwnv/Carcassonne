module GameModel where

import qualified Data.Map as Map

data Terrain = Ville | VilleBlason | Route  | Pre  
                deriving (Show, Eq)

data Tuile = Tuile
    { nord  :: Terrain
    , est   :: Terrain
    , sud   :: Terrain
    , ouest :: Terrain
    } deriving (Show, Eq)

-- Rajouter un maybe mais à discuter

type Coordonnee = (Int, Int)
type Plateau = Map.Map Coordonnee Tuile

rotate :: Tuile -> Tuile
rotate (Tuile n e s o) = (Tuile o n e s)

parseTile :: String -> Tuile
parseTile cs = do
    (n, s1) <- prochainChar s
    (e, s2) <- prochainChar s1
    (s, s3) <- prochainChar s2
    (o, _)  <- prochainChar s3
    return (Tuile n e s o)
    where
        prochainChar (x:xs) | x == '-' = prochainChar xs  
                            | otherwise = (x, xs)

sides :: Tuile -> (Terrain -> Terrain -> Terrain -> Terrain) -- récupérer les terrains (ville ou routes) d'une tuile
sides (Tuile n e s o) = (n e s o)
