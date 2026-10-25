// Public API origin used by the static FarmLink frontend.
// Keep this in one place so future backend deployments only require one change.
const FARMLINK_API_BASE_URL = 'https://farmlink-v0jh.onrender.com';

function farmlinkApiUrl(path) {
  return `${FARMLINK_API_BASE_URL}${path}`;
}
