import "./App.css";
import Board from "./components/Board";

export default function App() {
  return (
    <div className="app">
            <img src="/img/logo.png" alt="Carcassonne" className="logo" />
      <Board />
    </div>
  );
}