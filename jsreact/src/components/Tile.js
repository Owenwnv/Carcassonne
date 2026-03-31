import { codeToFileName } from "../utils/tileUtils";

export default function Tile({ code, rotation = 0, style = {} }) {
  if (!code) return null;
  return (
    <img
      src={`/img/tiles/${codeToFileName(code)}.jpg`}
      alt={code}
      style={{ transform: `rotate(${rotation}deg)`, ...style }}
      onError={e => { e.target.style.opacity = 0.3; }}
    />
  );
}