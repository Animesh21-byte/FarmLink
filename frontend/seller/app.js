const CREATE_CROP_URL = farmlinkApiUrl('/api/crops');

document.querySelector('#listingForm').addEventListener('submit', async event => {
  event.preventDefault();
  const form = event.currentTarget;
  const message = document.querySelector('#listingMessage');
  const payload = {
    name: document.querySelector('#name').value.trim(),
    quantity: Number(document.querySelector('#quantity').value),
    price: Number(document.querySelector('#pricePerKg').value),
    location: document.querySelector('#location').value.trim(),
    sellerEmail: sessionStorage.getItem("sellerEmail")
  };

  try {
    console.log(payload.sellerEmail);
    const response = await fetch(CREATE_CROP_URL, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload),
      credentials: "include"
    });
    if (!response.ok) throw new Error(`The server returned ${response.status}.`);
    message.textContent = 'Crop published successfully.';
    message.style.display = 'block';
    form.reset();
  } catch (error) {
    message.textContent = `Could not publish the crop. ${error.message}`;
    message.style.display = 'block';
  }
});
