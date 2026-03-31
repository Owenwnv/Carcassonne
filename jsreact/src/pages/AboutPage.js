export default function AboutPage({ goHome }) {
  return (
    <div className="about">
      <h1>Règles du jeu</h1>
      <h2>Placement de tuiles</h2>
      <p>Chaque tour, une tuile est piochée et doit être placée en respectant la compatibilité des bords : ville contre ville, route contre route, champ contre champ.</p>
      <h2>Meeples</h2>
      <p>Après avoir placé une tuile, le joueur peut poser un meeple sur l'un de ses segments à condition que ce segment ne soit pas déjà occupé.</p>
      <h2>Scoring</h2>
      <ul>
        <li><strong>Ville fermée :</strong> 2 pts par tuile (+ 2 pts par blason)</li>
        <li><strong>Route fermée :</strong> 1 pt par tuile</li>
        <li><strong>Abbaye complète :</strong> 9 pts</li>
        <li><strong>Champ (fin de partie) :</strong> 3 pts par ville complète adjacente</li>
      </ul>
      <h2>Architecture</h2>
      <ul>
        <li>Réflecteur → diffuse tous les messages WebSocket</li>
        <li>Supervisor Java → orchestre les tours (OFFERS, ELECTS, CLOSES)</li>
        <li>Arbitre Haskell → valide les coups (BLAMES, SCORES)</li>
        <li>Bot Java → joue automatiquement</li>
        <li>Interface React → visualise et joue en temps réel</li>
      </ul>
      <h2>Équipe AZWO</h2>
      <div className="team">
        {["Wassim Meghari","Zakaria Ait Lachguer","Abderazak Kassa Beghdouche","Owen Wanaverbecque"].map(n => (
          <span key={n} className="member">{n}</span>
        ))}
      </div>
      <div style={{marginTop:32}}>
        <button className="btn-secondary" onClick={goHome}>← Retour</button>
      </div>
    </div>
  );
}