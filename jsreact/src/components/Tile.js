import { useState } from 'react';
import { codeToFileName } from "../utils/tileUtils";

export default function Tile({ code }) {
  const [rotation, setRotation] = useState(0);

  if (!code) return <div className="tile empty" />;

  const fileName = codeToFileName(code);
  const imgSrc = `/img/tiles/${fileName}.jpg`;

  return (
    <img
      className="tile"
      src={imgSrc}
      alt={code}
      onClick={() => setRotation((r) => (r + 90) % 360)}
      style={{
        transform: `rotate(${rotation}deg)`
      }}
    />
  );
}