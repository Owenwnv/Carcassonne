const available=[
  "f-f-f-f:A",
  "f-f-r-f:A"
];

function rotateCode(code){
  const [sides,center] = code.split(":");
  const parts = sides.split("-");

  //rotation horaire
  const rotated = [parts[3],parts[0],parts[1],parts[2]].join("-");
  return center ? `${rotated}:${center}` : rotated;
}

function normalizeTile(code) {
  let current = code;
  for (let i = 0; i < 4; i++) {
    if (available.includes(current)) {
      return {
        base: current,
        rotation: i * 90
      };
    }
    current = rotateCode(current);
  }

  return{
    base: code,
    rotation: 0
  };
}

export default function Tile({ tile }) {
  if (!tile) return <div className="tile empty"></div>;
  const { base, rotation } = normalizeTile(tile);
  const imgPath = `/img/${base}.jpg`;
  return (
    <div className="tile">
      <img
        src={imgPath}
        alt={base}
        className="tile-img"
        style={{ transform: `rotate(${rotation}deg)` }}
        onError={(e) => {
          console.log("image introuvable:", imgPath);
          e.target.style.display = "none";
        }}
      />
    </div>
  );
}