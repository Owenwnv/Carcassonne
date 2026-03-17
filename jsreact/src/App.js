import "./App.css";
import board from "./data/board.json";

function Tile({tile}){
  if (!tile){
    return <div className="tile empty"></div>;
  }

  const parts=tile.split("-");
  const n=parts[0] || "";
  const e=parts[1] || "";
  const s=parts[2] || "";
  const w=parts[3] || "";

  return(
    <div className="tile">
      <div className="north">{n}</div>
      <div className="middle">
        <span>{w}</span>
        <span>{e}</span>
      </div>
      <div className="south">{s}</div>
    </div>
  );
}

function Board(){
  const size=2;
  const grid=[];

  for(let y=size; y>=-size; y--){
    const row = [];

    for (let x=-size; x<=size; x++){
      const key= `${x},${y}`;
      row.push(<Tile key={key} tile={board[key]} />);
    }

    grid.push(
      <div key={y} className="row">
        {row}
      </div>
    );
  }

  return <div className="board">{grid}</div>;
}

export default function App() {
  return (
    <div className="app">
      <h1>Carcassonne Viewer</h1>
      <Board />
    </div>
  );
}