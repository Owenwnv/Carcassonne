import Tile from "./Tile";

export default function Board({ board, onPlace, hoverPos, setHoverPos, currentTile, rotation }) {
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

              return (
                <div
                  key={key}
                  onClick={() => onPlace(x, y)}
                  onMouseEnter={() => setHoverPos(key)}
                  onMouseLeave={() => setHoverPos(null)}
                  style={{ position: "relative",
                    border: hoverPos === key ? "2px solid #4caf50" : "1px solid #ccc"
                   }}
                >
                  <Tile
                    code={board[key]?.code}
                    rotation={board[key]?.rotation}
                  />

                  {hoverPos === key && !board[key] && (
                    <div
                      style={{
                        position: "absolute",
                        top: 0,
                        left: 0,
                        opacity: 0.5,
                        pointerEvents: "none"
                      }}
                    >
                      <Tile code={currentTile} rotation={rotation} />
                    </div>
                  )}
                </div>
              );
            })}
          </div>
        );
      })}
    </div>
  );
}