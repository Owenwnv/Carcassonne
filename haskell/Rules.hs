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

