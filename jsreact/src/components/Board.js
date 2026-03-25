import { useEffect, useState } from "react";
import Tile from "./Tile";

export default function Board() {
  const size = 2;
  const [board, setBoard] = useState({
    "0,0": "f-f-r-f:A",
    "1,0": "r-f-f-f:A"
  });

  useEffect(() => {
    const socket = new WebSocket("ws://localhost:4000");

    socket.onopen = () => {
      console.log("Connecté au serveur Java");
    };

    socket.onmessage = (event) => {
      const data = JSON.parse(event.data);

      const formatted = {};

      data.forEach(tile => {
        formatted[`${tile.x},${tile.y}`] = tile.code;
      });

      setBoard(formatted);
    };

    socket.onerror = (err) => {
      console.log("Erreur WebSocket", err);
    };

    return () => socket.close();
  }, []);

  return (
    <div className="board">
      {[...Array(size * 2 + 1)].map((_, rowIndex) => {
        const y = size - rowIndex;

        return (
          <div key={y} className="row">
            {[...Array(size * 2 + 1)].map((_, colIndex) => {
              const x = colIndex - size;
              const key = `${x},${y}`;
              return <Tile key={key} tile={board[key]} />;
            })}
          </div>
        );
      })}
    </div>
  );
}