module Referee where

import GameModel
import Network.WebSockets
import Data.IORef


loop :: Connection -> IORef GameState -> IO ()
loop conn ref = do
    msg <- receiveData conn
    let parsed = parseMessage (words msg)
    case parsed of
        Just (OFFERS tuile joueur) -> handleOffers conn ref tuile joueur
        Just (PLACES src tuile x y meeple) -> handlePlaces conn ref src tuile x y meeple
        Just CLOSES -> handleFin conn ref
        _ -> loop conn ref


main :: IO ()
main = do
    conn <- connectTo "localhost" 3000 "/"
    ref  <- newIORef initState  
    sendTextData conn "referee ENTERS"
    sendTextData conn "referee ELECTS referee player" 
    loop conn ref


