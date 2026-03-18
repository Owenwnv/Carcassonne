import Tile from "./Tile";
import board from "../data/board.json";

export default function Board() {
  const size = 2;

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