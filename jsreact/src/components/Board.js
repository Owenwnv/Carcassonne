import { useRef, useState, useEffect, useCallback } from "react";
import { codeToFileAndRotation } from "../utils/tileUtils";

const TILE_SIZE = 72;
const GAP = 1;
const CELL = TILE_SIZE + GAP;

function getAdjacentPositions(board) {
  const placed = new Set(Object.keys(board));
  const candidates = new Set();
  for (const key of placed) {
    const [x, y] = key.split(",").map(Number);
    for (const [dx, dy] of [[1,0],[-1,0],[0,1],[0,-1]]) {
      const k = `${x+dx},${y+dy}`;
      if (!placed.has(k)) candidates.add(k);
    }
  }
  if (placed.size === 0) candidates.add("0,0");
  return candidates;
}

function MeepleOverlay({ sz, onMeeple, onNoMeeple }) {
  const zones = [
    { zone: "n", label: "▲", style: { gridArea:"n", alignSelf:"start",  justifySelf:"center" } },
    { zone: "e", label: "▶", style: { gridArea:"e", alignSelf:"center", justifySelf:"end" } },
    { zone: "s", label: "▼", style: { gridArea:"s", alignSelf:"end",   justifySelf:"center" } },
    { zone: "w", label: "◀", style: { gridArea:"w", alignSelf:"center", justifySelf:"start" } },
    { zone: "c", label: "●", style: { gridArea:"c", alignSelf:"center", justifySelf:"center" } },
  ];
  return (
    <div style={{ position:"absolute", inset:0, zIndex:10,
      display:"grid", gridTemplate:'"n n n" 1fr "w c e" 1fr "s s s" 1fr' }}>
      {zones.map(({ zone, label, style }) => (
        <button key={zone}
          onClick={(e) => { e.stopPropagation(); onMeeple(zone); }}
          style={{
            ...style,
            background: "rgba(33,150,243,0.85)",
            border: "2px solid #fff",
            borderRadius: "50%",
            width: Math.max(14, sz * 0.28),
            height: Math.max(14, sz * 0.28),
            cursor: "pointer",
            color: "#fff",
            fontSize: Math.max(8, sz * 0.14),
            display: "flex",
            alignItems: "center",
            justifyContent: "center",
            padding: 0,
            margin: 2,
            boxShadow: "0 1px 6px #0008",
          }}
          onMouseEnter={e => e.currentTarget.style.background = "rgba(33,150,243,1)"}
          onMouseLeave={e => e.currentTarget.style.background = "rgba(33,150,243,0.85)"}
          title={`Meeple ${zone.toUpperCase()}`}
        >
          {label}
        </button>
      ))}
      <button
        onClick={(e) => { e.stopPropagation(); onNoMeeple(); }}
        style={{
          position: "absolute", bottom: -22, left: "50%", transform: "translateX(-50%)",
          background: "#333", border: "1px solid #666", color: "#ccc",
          fontSize: Math.max(8, sz * 0.11), padding: "1px 6px", borderRadius: 3,
          cursor: "pointer", whiteSpace: "nowrap", zIndex: 11,
        }}
      >
        Sans meeple
      </button>
    </div>
  );
}

export default function Board({ board, currentTile, rotation, onPlace, meeplePhase, onMeeple, onNoMeeple }) {
  const containerRef = useRef(null);
  const [offset, setOffset] = useState({ x: 0, y: 0 });
  const [scale, setScale] = useState(1);
  const [hovering, setHovering] = useState(null);
  const dragging = useRef(false);
  const dragStart = useRef({ x: 0, y: 0 });
  const lastOffset = useRef({ x: 0, y: 0 });

  useEffect(() => {
    if (!containerRef.current) return;
    const rect = containerRef.current.getBoundingClientRect();
    setOffset({ x: rect.width / 2 - CELL / 2, y: rect.height / 2 - CELL / 2 });
  }, []);

  const onMouseDown = useCallback((e) => {
    if (e.button !== 0) return;
    dragging.current = true;
    dragStart.current = { x: e.clientX, y: e.clientY };
    lastOffset.current = { ...offset };
  }, [offset]);

  const onMouseMove = useCallback((e) => {
    if (!dragging.current) return;
    setOffset({
      x: lastOffset.current.x + (e.clientX - dragStart.current.x),
      y: lastOffset.current.y + (e.clientY - dragStart.current.y),
    });
  }, []);

  const onMouseUp = useCallback(() => { dragging.current = false; }, []);

  const onWheel = useCallback((e) => {
    e.preventDefault();
    setScale(s => Math.min(3, Math.max(0.2, s * (e.deltaY < 0 ? 1.1 : 0.9))));
  }, []);

  useEffect(() => {
    const el = containerRef.current;
    if (!el) return;
    el.addEventListener("wheel", onWheel, { passive: false });
    return () => el.removeEventListener("wheel", onWheel);
  }, [onWheel]);

  const placeables = getAdjacentPositions(board);

  const allKeys = [...Object.keys(board), ...placeables];
  if (meeplePhase) allKeys.push(`${meeplePhase.x},${meeplePhase.y}`);

  let minX = Infinity, maxX = -Infinity, minY = Infinity, maxY = -Infinity;
  for (const k of allKeys) {
    const [x, y] = k.split(",").map(Number);
    if (x < minX) minX = x; if (x > maxX) maxX = x;
    if (y < minY) minY = y; if (y > maxY) maxY = y;
  }
  if (!isFinite(minX)) { minX = -1; maxX = 1; minY = -1; maxY = 1; }
  minX -= 1; maxX += 1; minY -= 1; maxY += 1;

  const cells = [];
  for (let y = maxY; y >= minY; y--) {
    for (let x = minX; x <= maxX; x++) {
      const key = `${x},${y}`;
      const tile = board[key];
      const isPlaceable = !tile && placeables.has(key) && currentTile && !meeplePhase;
      const isHovered = hovering === key;
      const isMeepleTarget = meeplePhase && `${meeplePhase.x},${meeplePhase.y}` === key;
      const px = offset.x + (x - minX) * CELL * scale;
      const py = offset.y + (maxY - y) * CELL * scale;
      const sz = TILE_SIZE * scale;

      cells.push(
        <div
          key={key}
          className={`board-grid-cell${isPlaceable ? " placeable" : ""}`}
          style={{ left: px, top: py, width: sz, height: sz }}
          onClick={() => isPlaceable && onPlace(x, y)}
          onMouseEnter={() => isPlaceable && setHovering(key)}
          onMouseLeave={() => setHovering(null)}
        >
          {tile && (() => {
            const { file, rotation: rot } = codeToFileAndRotation(tile.code);
            return (
              <img src={`/img/tiles/${file}.jpg`} alt={tile.code}
                style={{ width:"100%", height:"100%", objectFit:"cover",
                  transform:`rotate(${rot}deg)`, display:"block", pointerEvents:"none" }}
                onError={e => { e.target.style.opacity = 0.3; }}
              />
            );
          })()}

          {isMeepleTarget && !tile && (() => {
            const { file, rotation: rot } = codeToFileAndRotation(meeplePhase.tileCode);
            return (
              <img src={`/img/tiles/${file}.jpg`} alt={meeplePhase.tileCode}
                style={{ width:"100%", height:"100%", objectFit:"cover",
                  transform:`rotate(${rot}deg)`, display:"block", pointerEvents:"none" }}
                onError={e => { e.target.style.opacity = 0.3; }}
              />
            );
          })()}

          {isMeepleTarget && (
            <MeepleOverlay sz={sz} onMeeple={onMeeple} onNoMeeple={onNoMeeple} />
          )}

          {isPlaceable && isHovered && (() => {
            const { file, rotation: baseRot } = codeToFileAndRotation(currentTile);
            const totalRot = (baseRot + rotation + 360) % 360;
            return (
              <img src={`/img/tiles/${file}.jpg`} alt="preview"
                style={{ position:"absolute", top:0, left:0, width:"100%", height:"100%",
                  objectFit:"cover", transform:`rotate(${totalRot}deg)`, opacity:0.5, pointerEvents:"none" }}
              />
            );
          })()}
        </div>
      );
    }
  }

  function recenter() {
    const rect = containerRef.current?.getBoundingClientRect();
    if (rect) setOffset({ x: rect.width/2 - CELL/2, y: rect.height/2 - CELL/2 });
    setScale(1);
  }

  return (
    <div ref={containerRef} className="board-area"
      onMouseDown={onMouseDown} onMouseMove={onMouseMove}
      onMouseUp={onMouseUp} onMouseLeave={onMouseUp}
    >
      <div style={{ position:"absolute", top:0, left:0, width:0, height:0 }}>
        {cells}
      </div>
      <div className="zoom-btns">
        <button className="zoom-btn" onClick={() => setScale(s => Math.min(3, s*1.2))}>+</button>
        <button className="zoom-btn" onClick={() => setScale(s => Math.max(0.2, s/1.2))}>−</button>
        <button className="zoom-btn" onClick={recenter}>⌖</button>
      </div>
    </div>
  );
}