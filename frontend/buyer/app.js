const CROPS_API_URL = farmlinkApiUrl('/api/crops');
let crops = [];

function cropValue(crop, ...keys) {
  return keys.map(key => crop[key]).find(value => value !== undefined && value !== null && value !== '') ?? '';
}
function createCropCard(crop) {
  const name = cropValue(crop, 'name', 'cropName', 'title') || 'Unnamed crop';
  const quantity = cropValue(crop, 'quantity', 'availableQuantity', 'stock');
  const price = cropValue(crop, 'price', 'price', 'rate');
  const location = cropValue(crop, 'location', 'city', 'farmLocation');
  const seller = cropValue(crop, 'sellerName', 'farmerName', 'seller') || 'Local farmer';
  const card = document.createElement('article'); card.className = 'crop-card';
  card.innerHTML = '<div class="crop-art">🌾</div><div class="crop-body"><h2></h2><p></p><div class="crop-meta"><strong></strong><button class="button contact-button" type="button">Contact farmer</button></div></div>';
  card.querySelector('h2').textContent = name;
  card.querySelector('p').textContent = `${seller}${location ? ` · ${location}` : ''}${quantity !== '' ? ` · ${quantity} kg available` : ''}`;
  card.querySelector('strong').textContent = price !== '' ? `₹${price} / kg` : 'Price on request';
  card.querySelector('.contact-button').addEventListener('click', event => { event.currentTarget.textContent = 'Enquiry sent'; event.currentTarget.disabled = true; });
  return card;
}
function renderCrops() {
  const term = document.querySelector('#cropSearch').value.toLowerCase();
  const grid = document.querySelector('#cropGrid'); grid.replaceChildren();
  const matching = crops.filter(crop => JSON.stringify(crop).toLowerCase().includes(term));
  if (!matching.length) { grid.textContent = 'No crops match your search.'; return; }
  matching.forEach(crop => grid.append(createCropCard(crop)));
}
async function loadCrops() {
  const message = document.querySelector('#marketplaceMessage');
  try {
    const response = await fetch(CROPS_API_URL,{
      method:"GET",
      credentials:"include"
    });
    if (!response.ok) throw new Error(`The server returned ${response.status}.`);
    const data = await response.json();
    crops = Array.isArray(data) ? data : (data.content || data.crops || []);
    renderCrops();
  } catch (error) {
    message.textContent = `Could not load crops. ${error.message}`;
    message.style.display = 'block';
  }
}
document.querySelector('#cropSearch').addEventListener('input', renderCrops);
loadCrops();
