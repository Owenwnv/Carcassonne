import { useState, useEffect, useRef, useCallback } from "react";
import Board from "../components/Board";
import Sidebar from "../components/Sidebar";

const REFLECTOR_URL = "ws://localhost:3000";
const params = new URLSearchParams(window.location.search);
const MY_ID = params.get("player") || "spectator";

export default function GamePage() {
  const [board, setBoard] = useState({});
  const [currentTile, setCurrentTile] = useState(null);
  const [currentPlayer, setCurrentPlayer] = useState(null);
  const [rotation, setRotation] = useState(0);
  const [players, setPlayers] = useState([]);
  const [scores, setScores] = useState({});
  const [deckCount] = useState(null);
  const [log, setLog] = useState([]);
  const [connected, setConnected] = useState(false);
  const [myTurn, setMyTurn] = useState(false);
  const wsRef = useRef(null);

  const addLog = useCallback((text, type = "info") => {
    setLog(prev => [...prev.slice(-199), { text, type }]);
  }, []);

  const sendMsg = useCallback((msg) => {
    if (wsRef.current?.readyState === WebSocket.OPEN) {
      wsRef.current.send(msg);
    }
  }, []);

  useEffect(() => {
    const ws = new WebSocket(REFLECTOR_URL);
    wsRef.current = ws;

    ws.onopen = () => {
  setConnected(true);
  if (MY_ID !== "spectator") {
    ws.send(`${MY_ID} ENTERS`);
    addLog(`Connecté comme ${MY_ID}`, "place");
  } else {
    addLog("Connecté comme spectateur", "info");
  }
};

    ws.onmessage = (evt) => {
      const words = evt.data.trim().split(/\s+/);
      if (words.length < 2) return;
      const [src, keyword, ...params] = words;
      switch (keyword) {
        case "OFFERS":
          setCurrentTile(params[0] || null);
          setCurrentPlayer(params[1] || null);
          setRotation(0);
          setMyTurn(params[1] === MY_ID);
          addLog(`→ OFFERS ${params[0]} pour ${params[1]}`, params[1] === MY_ID ? "score" : "info");
          break;
        case "PLACES": {
          const coordStr = params[1];
          if (coordStr?.includes(":")) {
            const [x, y] = coordStr.split(":").map(Number);
            setBoard(prev => ({ ...prev, [`${x},${y}`]: { code: params[0], rotation: 0 } }));
            addLog(`⬛ ${src} pose ${params[0]} en ${x}:${y}`, "place");
          }
          break;
        }
        case "SCORES": {
          const pts = parseInt(params[1], 10);
          if (!isNaN(pts)) {
            setScores(prev => ({ ...prev, [params[0]]: (prev[params[0]] || 0) + pts }));
            addLog(`★ ${params[0]} +${pts} pts`, "score");
          }
          break;
        }
        case "BLAMES":
          addLog(`✗ BLAME rang ${params[0]}: ${params[1]}`, "blame");
          break;
        case "ELECTS":
          if (params[1] === "player")
            setPlayers(prev => prev.includes(params[0]) ? prev : [...prev, params[0]]);
          addLog(`⚑ ${params[0]} = ${params[1]}`, "info");
          break;
        case "CLOSES":
          addLog("🏁 Partie terminée !", "score");
          setCurrentTile(null);
          setMyTurn(false);
          break;
        default: break;
      }
    };

    ws.onerror = () => {};
    ws.onclose = () => {
      setConnected(false);
      setMyTurn(false);
      addLog("Déconnecté", "blame");
    };

    return () => ws.close();
  }, [addLog]);

  function handlePlace(x, y) {
  if (!myTurn || !currentTile) return;
  
  // appliquer la rotation au code de la tuile
  let rotatedTile = currentTile;
  const turns = (rotation / 90) % 4;
  for (let i = 0; i < turns; i++) {
    const parts = rotatedTile.split("-");
    rotatedTile = `${parts[3]}-${parts[0]}-${parts[1]}-${parts[2]}`;
  }
  
  sendMsg(`${MY_ID} PLACES ${rotatedTile} ${x}:${y} none`);
  setMyTurn(false);
}

  return (
    <div className="game-layout">
      {myTurn && (
        <div style={{
          position: "absolute", top: 56, left: "50%", transform: "translateX(-50%)",
          background: "#c8960c", color: "#1a1208", padding: "6px 20px",
          borderRadius: 4, fontFamily: "Cinzel, serif", fontWeight: 700,
          fontSize: "0.85rem", letterSpacing: 2, zIndex: 20,
          boxShadow: "0 2px 16px #c8960c88"
        }}>
          À VOTRE TOUR — cliquez une case surlignée
        </div>
      )}
      <Board
        board={board}
        currentTile={myTurn ? currentTile : null}
        rotation={rotation}
        onPlace={handlePlace}
      />
      <Sidebar
        currentTile={currentTile}
        rotation={rotation}
        onRotate={() => setRotation(r => (r + 90) % 360)}
        players={players}
        scores={scores}
        currentPlayer={currentPlayer}
        myId={MY_ID}
        deckCount={deckCount}
        log={log}
        connected={connected}
      />
    </div>
  );
}