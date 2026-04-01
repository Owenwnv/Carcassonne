import { codeToFileAndRotation } from "../utils/tileUtils";

export default function Tile({ code, rotation = 0, style = {} }) {
  if (!code) return null;
  const { file, rotation: baseRot } = codeToFileAndRotation(code);
  return (
    <img
      src={`/img/tiles/${file}.jpg`}
      alt={code}
      style={{ transform: `rotate(${baseRot + rotation}deg)`, ...style }}
      onError={e => { e.target.style.opacity = 0.3; }}
    />
  );
}