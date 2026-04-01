import { useState, useEffect, useRef, useCallback } from "react";
import Board from "../components/Board";
import Sidebar from "../components/Sidebar";

//pour jouer sur 2 pc differents 
//const REFLECTOR_URL = "ws://172.18.12.94:3000";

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
  const [meeplePhase, setMeeplePhase] = useState(null);
  const wsRef = useRef(null);
  const pendingPlaceRef = useRef(null);
  const rankRef = useRef(1);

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

      const myRank = rankRef.current++;

      if (pendingPlaceRef.current) {
        const pending = pendingPlaceRef.current;
        const isBlameForPending = keyword === "BLAMES" && params[0] === String(pending.rank);
        if (isBlameForPending) {
          addLog(`✗ BLAME rang ${params[0]}: ${params[1]} — placement annulé`, "blame");
          pendingPlaceRef.current = null;
          if (pending.src === MY_ID) {
            setMeeplePhase(null);
            setMyTurn(true);
          }
          return;
        } else {
          setBoard(prev => ({ ...prev, [pending.key]: pending.tile }));
          addLog(`⬛ ${pending.src} pose ${pending.tileCode} en ${pending.x}:${pending.y}`, "place");
          pendingPlaceRef.current = null;
        }
      }

      switch (keyword) {
        case "OFFERS":
          setCurrentTile(params[0] || null);
          setCurrentPlayer(params[1] || null);
          setRotation(0);
          setMeeplePhase(null);
          setMyTurn(params[1] === MY_ID);
          addLog(`→ OFFERS ${params[0]} pour ${params[1]}`, params[1] === MY_ID ? "score" : "info");
          break;
        case "PLACES": {
          const coordStr = params[1];
          if (coordStr?.includes(":")) {
            const [x, y] = coordStr.split(":").map(Number);
            pendingPlaceRef.current = {
              rank: myRank,
              key: `${x},${y}`,
              tile: { code: params[0], rotation: 0 },
              tileCode: params[0],
              src, x, y
            };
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
          if (pendingPlaceRef.current) {
            const p = pendingPlaceRef.current;
            setBoard(prev => ({ ...prev, [p.key]: p.tile }));
            pendingPlaceRef.current = null;
          }
          addLog("🏁 Partie terminée !", "score");
          setCurrentTile(null);
          setMyTurn(false);
          setMeeplePhase(null);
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

  const pendingMoveRef = useRef(null);

  function handlePlace(x, y) {
    if (!myTurn || !currentTile) return;

    let rotatedTile = currentTile;
    const turns = (rotation / 90) % 4;
    for (let i = 0; i < turns; i++) {
      const parts = rotatedTile.split("-");
      rotatedTile = `${parts[3]}-${parts[0]}-${parts[1]}-${parts[2]}`;
    }

    pendingMoveRef.current = { x, y, tileCode: rotatedTile };
    setMyTurn(false);
    setMeeplePhase({ x, y, tileCode: rotatedTile });
  }

  function handleMeeple(segment) {
    if (!pendingMoveRef.current) return;
    const { x, y, tileCode } = pendingMoveRef.current;
    sendMsg(`${MY_ID} PLACES ${tileCode} ${x}:${y} ${segment}`);
    pendingMoveRef.current = null;
    setMeeplePhase(null);
  }

  function handleNoMeeple() {
    if (!pendingMoveRef.current) return;
    const { x, y, tileCode } = pendingMoveRef.current;
    sendMsg(`${MY_ID} PLACES ${tileCode} ${x}:${y} none`);
    pendingMoveRef.current = null;
    setMeeplePhase(null);
  }

  return (
    <div className="game-layout">
      {myTurn && !meeplePhase && (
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
      {meeplePhase && (
        <div style={{
          position: "absolute", top: 56, left: "50%", transform: "translateX(-50%)",
          background: "#2196f3", color: "#fff", padding: "6px 20px",
          borderRadius: 4, fontFamily: "Cinzel, serif", fontWeight: 700,
          fontSize: "0.85rem", letterSpacing: 2, zIndex: 20,
          boxShadow: "0 2px 16px #2196f388"
        }}>
          PLACER UN MEEPLE — choisissez une zone ou passez
        </div>
      )}
      <Board
        board={board}
        currentTile={myTurn && !meeplePhase ? currentTile : null}
        rotation={rotation}
        onPlace={handlePlace}
        meeplePhase={meeplePhase}
        onMeeple={handleMeeple}
        onNoMeeple={handleNoMeeple}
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
        meeplePhase={meeplePhase}
        onNoMeeple={handleNoMeeple}
      />
    </div>
  );
}