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