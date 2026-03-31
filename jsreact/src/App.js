import { useState } from "react";
import "./App.css";
import HomePage from "./pages/HomePage";
import GamePage from "./pages/GamePage";
import AboutPage from "./pages/AboutPage";

export default function App() {
  const [page, setPage] = useState("home");
  return (
    <div className="app">
      <nav className="nav">
        <span className="nav-logo">⚔ CARCASSONNE</span>
        <span className="nav-sep" />
        <button className={`nav-btn${page==="home"?" active":""}`} onClick={() => setPage("home")}>Accueil</button>
        <button className={`nav-btn${page==="game"?" active":""}`} onClick={() => setPage("game")}>Partie</button>
        <button className={`nav-btn${page==="about"?" active":""}`} onClick={() => setPage("about")}>Règles</button>
      </nav>
      {page === "home"  && <HomePage goToGame={() => setPage("game")} goToAbout={() => setPage("about")} />}
      {page === "game"  && <GamePage />}
      {page === "about" && <AboutPage goHome={() => setPage("home")} />}
    </div>
  );
}