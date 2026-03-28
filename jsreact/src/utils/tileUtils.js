export function codeToFileName(code) {
  let file = code;

  file = file.replace(':', '_');

  if (/[A-Z]/.test(code)) {
    file = file.toLowerCase() + '_shield';
  } else {
    file = file.toLowerCase();
  }

  return file;
}