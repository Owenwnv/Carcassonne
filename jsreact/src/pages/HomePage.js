export default function HomePage({ goToGame, goToAbout }) {
  return (
    <div className="home">
      <img src="/img/logo.png" alt="Carcassonne" className="home-logo" />
      <div>
        <div className="home-title">CARCASSONNE</div>
        <div className="home-subtitle">Competitive Coding Protocol</div>
      </div>
      <div className="home-btns">
        <button className="btn-primary" onClick={goToGame}>Jouer</button>
        <button className="btn-secondary" onClick={goToAbout}>Règles</button>
      </div>
    </div>
  );
}