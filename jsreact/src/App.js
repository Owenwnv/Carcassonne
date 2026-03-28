import { useState } from "react";
import "./App.css";

import HomePage from "./pages/HomePage";
import GamePage from "./pages/GamePage";
import AboutPage from "./pages/AboutPage";

export default function App() {
  const [page, setPage] = useState("home");

  return (
    <div className="app">
      {page === "home" && (
        <HomePage
          goToGame={() => setPage("game")}
          goToAbout={() => setPage("about")}
        />
      )}

      {page === "game" && <GamePage />}

      {page === "about" && (
        <AboutPage goHome={() => setPage("home")} />
      )}
    </div>
  );
}