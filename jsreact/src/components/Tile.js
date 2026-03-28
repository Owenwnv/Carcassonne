import { codeToFileName } from "../utils/tileUtils";

export default function Tile({ code, rotation = 0 }) {
  if (!code) return <div className="tile empty" />;

  const fileName = codeToFileName(code);
  const imgSrc = `/img/tiles/${fileName}.jpg`;

  return (
    <img
      className="tile"
      src={imgSrc}
      alt={code}
      style={{
        transform: `rotate(${rotation}deg)`,
        transition: "transform 0.3s"
      }}
    />
  );
}