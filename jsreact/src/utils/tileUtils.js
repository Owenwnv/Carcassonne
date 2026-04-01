// Liste exhaustive des fichiers dispo (sans .jpg)
const VALID_TILES = new Set([
  "C-C-C-C_shield","C-C-f-C_shield","C-C-f-f_shield","C-C-frf1-C_shield",
  "C-frf0-f0rf-C_shield","c-c-f-c","c-c-f-f","c-c-frf1-c","c-c0-f-f",
  "c-f-c-f","c-f-f-f","c-f-frf0-rf","c-frf0-f0-f0rf","c-frf0-f0rf-c",
  "c-frf0-f0rf-f","c-frf0-f0rf1-r","f-C-f-C_shield","f-c-f-c",
  "f-f-f-f_A","f-f-frf0-f0rf","f-f-r-f_A","f-r-r-r","frf0-f0-f0rf-f","r-r-r-r"
]);

// Fait tourner un code d'un quart de tour horaire
function rotateCode(code) {
  if (code.includes(":A")) return code;
  const parts = code.split("-");
  return `${parts[3]}-${parts[0]}-${parts[1]}-${parts[2]}`;
}

// Retourne { file, rotation } où rotation est en degrés CSS à appliquer.
// On cherche le fichier canonique en tournant le code ; la CSS doit compenser
// dans le sens inverse (si on a tourné i fois le code pour trouver le fichier,
// l'image canonique est en avance de i*90° → on applique -i*90 pour revenir).
export function codeToFileAndRotation(code) {
  if (!code) return { file: "", rotation: 0 };

  if (code.includes(":A")) return { file: code.replace(":A", "_A"), rotation: 0 };

  const base = code.split(":")[0];
  let current = base;
  for (let i = 0; i < 4; i++) {
    const parts = current.split("-").slice(0, 4);
    const hasShield = parts.some(p => p[0] === "C");
    const candidate = hasShield ? current + "_shield" : current;
    if (VALID_TILES.has(candidate)) return { file: candidate, rotation: (-i * 90 + 360) % 360 };
    current = rotateCode(current);
  }

  console.warn("Tuile inconnue:", code);
  return { file: base, rotation: 0 };
}

// Rétrocompatibilité — retourne juste le nom de fichier
export function codeToFileName(code) {
  return codeToFileAndRotation(code).file;
}

export function getBorderType(side) {
  if (!side) return "f";
  const c = side[0].toLowerCase();
  if (c === "c") return "c";
  if (c === "r" || side.toLowerCase().includes("r")) return "r";
  return "f";
}

export function getTileBorders(code) {
  if (!code) return ["f","f","f","f"];
  const base = code.split(":")[0];
  const parts = base.split("-");
  if (parts.length < 4) return ["f","f","f","f"];
  return parts.slice(0,4).map(getBorderType);
}

export const PLAYER_COLORS = [
  "#e63946", "#2196f3", "#4caf50", "#ff9800",
  "#9c27b0", "#00bcd4", "#ff5722", "#795548"
];