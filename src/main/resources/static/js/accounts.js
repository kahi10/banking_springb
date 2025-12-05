function accountsData() {
    return {
        accounts: [],
        loading: true,
        error: null,

        // Données du formulaire
        newAccount: {
            name: '',
            type: 'COMPTE_COURANT',
            amountCents: 0
        },
        submitting: false,
        successMessage: null,

        init() {
            // Authentification
            if (!isAuthenticated()) {
                window.location.href = '/login';
                return;
            }

            // Charger les comptes
            this.fetchAccounts();
        },

        apiEndpoint() {
            return '/api/clients/accounts';
        },

        getAuthHeaders() {
            const token = getToken();
            return {
                'Accept': 'application/json',
                'Authorization': `Bearer ${token}`
            };
        },

        async fetchAccounts() {
            this.loading = true;
            this.error = null;
            this.accounts = [];

            try {
                const res = await fetch(this.apiEndpoint(), {
                    method: 'GET',
                    headers: this.getAuthHeaders()
                });

                if (res.status === 401) {
                    // Token invalide
                    logout();
                    return;
                }

                if (!res.ok) {
                    const text = await res.text();
                    this.error = `Erreur ${res.status} : ${text || res.statusText}`;
                    return;
                }

                const data = await res.json();
                this.accounts = data;
                console.log('Comptes récupérés:', this.accounts);
            } catch (e) {
                console.error(e);
                this.error = "Erreur réseau ou inattendue — voir console.";
            } finally {
                this.loading = false;
            }
        },

        async createAccount() {
            // Validation
            if (!this.newAccount.name.trim()) {
                this.error = "Le nom du compte est obligatoire.";
                return;
            }

            this.submitting = true;
            this.error = null;
            this.successMessage = null;

            try {
                const res = await fetch(this.apiEndpoint(), {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        ...this.getAuthHeaders()
                    },
                    body: JSON.stringify({
                        name: this.newAccount.name.trim(),
                        type: this.newAccount.type,
                        amountCents: parseInt(this.newAccount.amountCents, 10)
                    })
                });

                if (res.status === 401) {
                    // Token invalide
                    logout();
                    return;
                }

                if (!res.ok) {
                    const text = await res.text();
                    this.error = `Erreur ${res.status} : ${text || res.statusText}`;
                    return;
                }

                this.successMessage = "✓ Compte créé avec succès !";

                // Réinitialiser le formulaire
                this.newAccount = {
                    name: '',
                    type: 'COMPTE_COURANT',
                    amountCents: 0
                };

                // Rafraîchir la liste
                await this.fetchAccounts();

                setTimeout(() => {
                    this.successMessage = null;
                }, 4000);

            } catch (e) {
                console.error(e);
                this.error = "Erreur réseau ou inattendue — voir console.";
            } finally {
                this.submitting = false;
            }
        },

        formatAmount(cents) {
            const euros = cents / 100;
            return new Intl.NumberFormat('fr-FR', {
                style: 'currency',
                currency: 'EUR'
            }).format(euros);
        },

        // Déconnexion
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

function logout() {
    localStorage.removeItem(TOKEN_KEY);
    window.location.href = '/login';
}
