import Tile from "./Tile";

export default function Sidebar({ tile, rotation, onRotate }) {
  return (
    <div style={{ marginLeft: "20px" }}>
      <h2>Tuile</h2>

      <Tile code={tile} rotation={rotation} />

      <button onClick={onRotate}>
        Rotate
      </button>
    </div>
  );
}