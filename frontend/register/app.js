const REGISTER_URL = 'http://localhost:9090/api/register';

document.querySelector('#registerForm').addEventListener('submit', async event => {
  event.preventDefault();
  const form = event.currentTarget;
  const message = document.querySelector('#formMessage');
  message.style.display = 'none';

  if (!form.checkValidity()) { form.reportValidity(); return; }
  if (document.querySelector('#password').value !== document.querySelector('#confirmPassword').value) {
    message.textContent = 'Passwords do not match.';
    message.style.display = 'block';
    return;
  }

  const payload = {
    "name": document.querySelector('#name').value.trim(),
    "role": document.querySelector('#role').value,
    "email": document.querySelector('#email').value.trim(),
    "phone": document.querySelector('#phone').value.trim(),
    "password": document.querySelector('#password').value
  };

  try {
    const response = await fetch(REGISTER_URL, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Accept': 'application/json' },
      body: JSON.stringify(payload)
    });
    if (response.status === 409) throw new Error('This username or email is already registered.');
    if (!response.ok) throw new Error('Registration could not be completed. Please try again.');
    window.location.assign('../index.html');
  } catch (error) {
    message.textContent = error.message;
    message.style.display = 'block';
  }
});
