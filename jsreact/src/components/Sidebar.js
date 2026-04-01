import { codeToFileName, PLAYER_COLORS } from "../utils/tileUtils";

export default function Sidebar({ currentTile, rotation, onRotate, players, scores, currentPlayer, myId, deckCount, log, connected, meeplePhase, onNoMeeple }) {
  const maxScore = Math.max(1, ...Object.values(scores));
  return (
    <div className="sidebar">
      <div className="sidebar-section" style={{paddingBottom:10}}>
        <div style={{display:"flex", alignItems:"center", gap:8}}>
          <div className={`status-dot ${connected ? "connected" : "error"}`} />
          <span style={{fontSize:"0.75rem", color: connected ? "#4caf50" : "#e63946"}}>
            {connected ? "Connecté au serveur" : "En attente du serveur…"}
          </span>
        </div>
      </div>
      <div className="sidebar-section">
        <div className="sidebar-title">Tuile courante</div>
        {currentTile ? (
          <div className="current-tile-wrap">
            <img
              src={`/img/tiles/${codeToFileName(currentTile)}.jpg`}
              alt={currentTile}
              className="current-tile-img"
              style={{transform:`rotate(${rotation}deg)`}}
              onError={e => { e.target.style.opacity=0.3; }}
            />
            <div className="current-tile-code">{currentTile}</div>
            {meeplePhase ? (
              <button className="rotate-btn" onClick={onNoMeeple} style={{background:"#333", borderColor:"#666", color:"#ccc"}}>
                ✕ Sans meeple
              </button>
            ) : (
              <button className="rotate-btn" onClick={onRotate}>↻ Rotation</button>
            )}
          </div>
        ) : (
          <div style={{color:"var(--text-muted)", fontSize:"0.8rem", textAlign:"center", padding:"12px 0"}}>
            En attente d'une tuile…
          </div>
        )}
      </div>
      {players.length > 0 && (
        <div className="sidebar-section">
          <div className="sidebar-title">Joueurs</div>
          {players.map((pid, i) => (
            <div key={pid} className="turn-info" style={{marginBottom:6}}>
              <div className="player-dot" style={{background: PLAYER_COLORS[i % PLAYER_COLORS.length]}} />
              <span style={{fontSize:"0.85rem", color: PLAYER_COLORS[i % PLAYER_COLORS.length], fontWeight:700}}>{pid}</span>
              {pid === currentPlayer && <span className="my-turn-badge">JOUE</span>}
              {pid === myId && pid !== currentPlayer && <span className="my-turn-badge" style={{background:"#2196f3"}}>VOUS</span>}
            </div>
          ))}
        </div>
      )}
      {Object.keys(scores).length > 0 && (
        <div className="sidebar-section">
          <div className="sidebar-title">Scores</div>
          {Object.entries(scores).sort((a,b) => b[1]-a[1]).map(([pid, pts], i) => {
            const idx = players.indexOf(pid);
            const color = PLAYER_COLORS[(idx >= 0 ? idx : i) % PLAYER_COLORS.length];
            return (
              <div key={pid} className="score-row">
                <div className="player-dot" style={{background:color}} />
                <span style={{fontSize:"0.78rem", color:"var(--text)", minWidth:60, overflow:"hidden", textOverflow:"ellipsis", whiteSpace:"nowrap"}}>{pid}</span>
                <div className="score-bar-bg">
                  <div className="score-bar-fill" style={{width:`${(pts/maxScore)*100}%`, background:color}} />
                </div>
                <span className="score-val" style={{color}}>{pts}</span>
              </div>
            );
          })}
        </div>
      )}
      <div className="sidebar-section">
        <div className="sidebar-title">Pioche</div>
        <div className="deck-info">
          <span className="deck-count">{deckCount !== null ? deckCount : "–"}</span>
          <span>tuiles restantes</span>
        </div>
      </div>
      <div className="sidebar-section" style={{flex:1}}>
        <div className="sidebar-title">Journal</div>
        <div className="log-list">
          {log.slice(-30).reverse().map((entry, i) => (
            <div key={i} className={`log-item ${entry.type}`}>{entry.text}</div>
          ))}
        </div>
      </div>
    </div>
  );
}