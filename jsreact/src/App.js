import "./App.css";
import GamePage from "./GamePage";

export default function App() {
  return (
    <div className="app">
      <img src="/img/logo.png" alt="Carcassonne" className="logo" />
      <GamePage />
    </div>
  );
}