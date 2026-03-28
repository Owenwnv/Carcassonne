export default function HomePage({ goToGame, goToAbout }) {
  return (
    <div style={{ textAlign: "center", marginTop: "100px" }}>
      <img src="/img/logo.png" alt="Carcassonne" />

      <h1>Carcassonne</h1>

      <button onClick={goToGame}>Jouer</button>
      <button onClick={goToAbout}>Règles</button>
    </div>
  );
}