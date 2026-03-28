import { useState } from "react";
import Board from "../components/Board";
import Sidebar from "../components/Sidebar";

export default function GamePage() {
  const [board, setBoard] = useState({});
  const [currentTile, setCurrentTile] = useState("f-f-r-f:A");
  const [rotation, setRotation] = useState(0);
  const [hoverPos, setHoverPos] = useState(null);

  function handlePlaceTile(x, y) {
    const key = `${x},${y}`;

    if (board[key]) return;

    setBoard({
      ...board,
      [key]: {
        code: currentTile,
        rotation: rotation
      }
    });
  }

  function rotateTile() {
    setRotation((prev) => (prev + 90) % 360);
  }

  return (
    <div style={{ display: "flex",
          justifyContent: "center",
          alignItems: "flex-start",
          gap: "40px",
          marginTop: "20px"
          }}>
      <Board
        board={board}
        onPlace={handlePlaceTile}
        hoverPos={hoverPos}
        setHoverPos={setHoverPos}
        currentTile={currentTile}
        rotation={rotation}
      />

      <Sidebar
        tile={currentTile}
        rotation={rotation}
        onRotate={rotateTile}
      />
    </div>
  );
}