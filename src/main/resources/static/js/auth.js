// Utils

const TOKEN_KEY = 'jwt';

function saveToken(token) {
    localStorage.setItem(TOKEN_KEY, token);
}

function getToken() {
    return localStorage.getItem(TOKEN_KEY);
}

function removeToken() {
    localStorage.removeItem(TOKEN_KEY);
}

function isAuthenticated() {
    return !!getToken();
}

function decodeJWT(token) {
    try {
        const base64Url = token.split('.')[1];
        const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');
        const jsonPayload = decodeURIComponent(atob(base64).split('').map(function(c) {
            return '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2);
        }).join(''));
        return JSON.parse(jsonPayload);
    } catch (e) {
        console.error('Erreur lors du décodage du JWT:', e);
        return null;
    }
}

function getClientIdFromToken() {
    const token = getToken();
    if (!token) return null;

    const payload = decodeJWT(token);
    return payload?.clientId || null;
}

function logout() {
    removeToken();
    window.location.href = '/login';
}

// Login
function loginData() {
    return {
        credentials: {
            login: '',
            password: ''
        },
        submitting: false,
        error: null,

        checkAlreadyLoggedIn() {
            if (isAuthenticated()) {
                window.location.href = '/accounts';
            }
        },

        async login() {
            // Validation
            if (!this.credentials.login.trim() || !this.credentials.password.trim()) {
                this.error = "Veuillez remplir tous les champs.";
                return;
            }

            this.submitting = true;
            this.error = null;

            try {
                const response = await fetch('/api/auth/login', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        'Accept': 'application/json'
                    },
                    body: JSON.stringify({
                        login: this.credentials.login.trim(),
                        password: this.credentials.password
                    })
                });

                if (!response.ok) {
                    const errorData = await response.json().catch(() => ({}));
                    this.error = errorData.message || `Erreur ${response.status}: Identifiants incorrects`;
                    return;
                }

                const data = await response.json();

                // Sauvegarder le token
                saveToken(data.token);

                console.log('Connexion réussie:', data);

                // Redirection vers les comptes
                window.location.href = '/accounts';

            } catch (e) {
                console.error('Erreur lors de la connexion:', e);
                this.error = "Erreur réseau. Veuillez réessayer.";
            } finally {
                this.submitting = false;
            }
        }
    }
}

// Register
function registerData() {
    return {
        userData: {
            login: '',
            firstName: '',
            lastName: '',
            password: '',
            confirmPassword: ''
        },
        submitting: false,
        error: null,

        checkAlreadyLoggedIn() {
            if (isAuthenticated()) {
                window.location.href = '/accounts';
            }
        },

        async register() {
            // Validation
            if (!this.userData.login.trim() ||
                !this.userData.firstName.trim() ||
                !this.userData.lastName.trim() ||
                !this.userData.password.trim()) {
                this.error = "Veuillez remplir tous les champs.";
                return;
            }

            if (this.userData.password !== this.userData.confirmPassword) {
                this.error = "Les mots de passe ne correspondent pas.";
                return;
            }

            this.submitting = true;
            this.error = null;

            try {
                const response = await fetch('/api/auth/register', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        'Accept': 'application/json'
                    },
                    body: JSON.stringify({
                        login: this.userData.login.trim(),
                        firstName: this.userData.firstName.trim(),
                        lastName: this.userData.lastName.trim(),
                        password: this.userData.password
                    })
                });

                if (!response.ok) {
                    const errorData = await response.json().catch(() => ({}));
                    this.error = errorData.message || `Erreur ${response.status}: Impossible de créer le compte`;
                    return;
                }

                const data = await response.json();

                // Sauvegarder le token
                saveToken(data.token);

                console.log('Inscription réussie:', data);

                // Redirection
                window.location.href = '/accounts';

            } catch (e) {
                console.error('Erreur lors de l\'inscription:', e);
                this.error = "Erreur réseau. Veuillez réessayer.";
            } finally {
                this.submitting = false;
            }
        }
    }
}