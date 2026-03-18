export default function Tile({ tile }) {
  if (!tile) return <div className="tile empty"></div>;

  const [n, e, s, w] = tile.split("-");

  return (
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
