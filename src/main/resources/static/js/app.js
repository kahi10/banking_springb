function clientsData() {
    console.log('Inside function');
    return {
        clients: [],
        filteredClients: [],
        searchQuery: '',
        loading: true,
        error: null,
        currentClientId: null, // ID du client connecté

        init() {
            // Authentification
            if (!isAuthenticated()) {
                window.location.href = '/login';
                return;
            }

            // Récupérer le clientId
            this.currentClientId = getClientIdFromToken();

            this.fetchClients();
        },

        getAuthHeaders() {
            const token = getToken();
            return {
                'Accept': 'application/json',
                'Authorization': `Bearer ${token}`
            };
        },

        async fetchClients() {
            this.loading = true;
            this.error = null;

            try {
                const response = await fetch('/clients', {
                    headers: this.getAuthHeaders()
                });

                if (response.status === 401) {
                    // Token invalide
                    logout();
                    return;
                }

                if (!response.ok) {
                    throw new Error(`Erreur ${response.status}: ${response.statusText}`);
                }

                const data = await response.json();
                this.clients = data;
                this.filteredClients = data;

                console.log('Clients chargés:', this.clients);
                console.log('Client connecté ID:', this.currentClientId);
            } catch (e) {
                console.error('Erreur lors du chargement:', e);
                this.error = `Erreur : ${e.message}`;
            } finally {
                this.loading = false;
            }
        },

        filterClients() {
            const query = this.searchQuery.toLowerCase().trim();

            if (!query) {
                this.filteredClients = this.clients;
                return;
            }

            this.filteredClients = this.clients.filter(client => {
                const firstName = client.firstName?.toLowerCase() || '';
                const lastName = client.lastName?.toLowerCase() || '';

                return firstName.includes(query) || lastName.includes(query);
            });
        },

        isCurrentClient(clientId) {
            return clientId === this.currentClientId;
        },

        logout() {
            logout();
        }
    }
}

// Utils
const TOKEN_KEY = 'jwt';

function getToken() {
    return localStorage.getItem(TOKEN_KEY);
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
    localStorage.removeItem(TOKEN_KEY);
    window.location.href = '/login';
}
