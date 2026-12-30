const LOGIN_URL = farmlinkApiUrl('/auth/login');

document.querySelector('#loginForm').addEventListener('submit', async event => {
    event.preventDefault();

    const form = event.currentTarget;
    const errorMessage = document.querySelector('.wrong-credentials');

    errorMessage.style.display = 'none';

    if (!form.checkValidity()) {
        form.reportValidity();
        return;
    }

    const payload = {
        username: document.getElementById("email").value.trim(),
        password: document.getElementById("password").value
    };

    try {
        const response = await fetch(LOGIN_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Accept': 'application/json'
            },
            body: JSON.stringify(payload),
            credentials: 'include'
        });

        if (!response.ok) {
            throw new Error('Invalid email or password.');
        }

        const data = await response.json();

        const role = String(data.role || '').toUpperCase();

        if (role === 'SELLER') {
            sessionStorage.setItem('sellerEmail', data.email || '');
            window.location.assign('seller/index.html');
        }
        else if (role === 'BUYER') {
            window.location.assign('buyer/index.html');
        }
        else {
            throw new Error('Your account does not have a valid role.');
        }

    } catch (error) {
        errorMessage.textContent = error.message;
        errorMessage.style.display = 'block';
    }
});