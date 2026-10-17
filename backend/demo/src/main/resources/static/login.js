const LOGIN_URL = 'http://localhost:9090/api/login';

document.querySelector('#loginForm').addEventListener('submit', async event => {
  event.preventDefault();
  const form = event.currentTarget;
  const errorMessage = document.querySelector('.wrong-credentials');
  errorMessage.style.display = 'none';

  if (!form.checkValidity()) { form.reportValidity(); return; }

  const payload = {
    email: document.querySelector('#email').value.trim(),
    password: document.querySelector('#password').value,
    remember: document.querySelector('[name="remember"]').checked
  };

  try {
    const response = await fetch(LOGIN_URL, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Accept': 'application/json' },
      credentials: 'same-origin',
      body: JSON.stringify(payload)
    });
    if (!response.ok) throw new Error('Invalid email or password.');

    const data = await response.json();
    sessionStorage.setItem('sellerEmail',data.email || '');
    console.log("email = "+data.email);
    const role = String(data.role || data.userRole || '').toUpperCase();
    if (role == 'SELLER') window.location.assign('seller/index.html');
    else if (role == 'BUYER') window.location.assign('buyer/index.html');
    else throw new Error('Your account does not have a valid role.');
  } catch (error) {
    errorMessage.textContent = error.message;
    errorMessage.style.display = 'block';
  }
});
