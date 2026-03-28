import Tile from "./Tile";

export default function Sidebar({ tile, rotation, onRotate }) {
  return (
    <div style={{
      marginLeft: "40px",
      padding: "20px",
      border: "1px solid #ccc",
      background: "#f9f9f9",
      borderRadius: "10px"
    }}>
      <h2>Tuile</h2>

        <div style={{ marginBottom: "10px" }}>
            <Tile code={tile} rotation={rotation} />
        </div>
      <button onClick={onRotate}>
        Rotate
      </button>
    </div>
  );
}