export function codeToFileName(code) {
  if (!code) return "";
  let file = code.replace(":", "_");
  if (code.includes(":")) {
    return file;
  }

  if (code.includes("C")) {
    return file + '_shield';
  }

  return file;
}