const LOCAL = false;

const FARMLINK_API_BASE_URL = LOCAL
    ? "http://localhost:9090"
    : "https://farmlink-v0jh.onrender.com";

function farmlinkApiUrl(path) {
  return `${FARMLINK_API_BASE_URL}${path}`;
}