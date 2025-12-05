function stocksData() {
    return {
        stocks: [],
        loading: true,
        error: null,

        // Données du formulaire
        newStock: {
            symbol: '',
            isin: '',
            price: '',
            name: '',
            updatedAt: ''
        },
        submitting: false,
        successMessage: null,

        init() {
            // Authentification
            if (!isAuthenticated()) {
                window.location.href = '/login';
                return;
            }

            this.setCurrentDateTime();

            this.fetchStocks();
        },

        setCurrentDateTime() {
            const now = new Date();
            const year = now.getFullYear();
            const month = String(now.getMonth() + 1).padStart(2, '0');
            const day = String(now.getDate()).padStart(2, '0');
            const hours = String(now.getHours()).padStart(2, '0');
            const minutes = String(now.getMinutes()).padStart(2, '0');

            this.newStock.updatedAt = `${year}-${month}-${day}T${hours}:${minutes}`;
        },

        apiEndpoint() {
            return '/api/stocks/';
        },

        getAuthHeaders() {
            const token = getToken();
            return {
                'Accept': 'application/json',
                'Authorization': `Bearer ${token}`
            };
        },

        async fetchStocks() {
            this.loading = true;
            this.error = null;
            this.stocks = [];

            try {
                const res = await fetch(this.apiEndpoint(), {
                    method: 'GET',
                    headers: this.getAuthHeaders()
                });

                if (res.status === 401) {
                    logout();
                    return;
                }

                if (!res.ok) {
                    const text = await res.text();
                    this.error = `Erreur ${res.status} : ${text || res.statusText}`;
                    return;
                }

                const data = await res.json();
                this.stocks = data;
                console.log('Actions récupérées:', this.stocks);
            } catch (e) {
                console.error(e);
                this.error = "Erreur réseau ou inattendue — voir console.";
            } finally {
                this.loading = false;
            }
        },

        async createStock() {
            // Validation
            if (!this.validateForm()) {
                return;
            }

            this.submitting = true;
            this.error = null;
            this.successMessage = null;

            try {
                const formattedDate = this.formatDateForBackend(this.newStock.updatedAt);

                const res = await fetch(this.apiEndpoint(), {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        ...this.getAuthHeaders()
                    },
                    body: JSON.stringify({
                        symbol: this.newStock.symbol.trim(),
                        isin: this.newStock.isin.trim(),
                        price: parseInt(this.newStock.price, 10),
                        name: this.newStock.name.trim(),
                        updatedAt: formattedDate
                    })
                });

                if (res.status === 401) {
                    logout();
                    return;
                }

                if (!res.ok) {
                    const text = await res.text();
                    this.error = `Erreur ${res.status} : ${text || res.statusText}`;
                    return;
                }

                this.successMessage = "✓ Action ajoutée avec succès !";

                // Réinitialiser le formulaire
                this.newStock = {
                    symbol: '',
                    isin: '',
                    price: '',
                    name: '',
                    updatedAt: ''
                };
                this.setCurrentDateTime();

                // Refresh
                await this.fetchStocks();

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

        validateForm() {
            if (!this.newStock.symbol.trim()) {
                this.error = "Le symbole est obligatoire.";
                return false;
            }
            if (this.newStock.symbol.trim().length > 50) {
                this.error = "Le symbole ne peut pas dépasser 50 caractères.";
                return false;
            }

            if (!this.newStock.isin.trim()) {
                this.error = "Le code ISIN est obligatoire.";
                return false;
            }
            if (this.newStock.isin.trim().length !== 12) {
                this.error = "Le code ISIN doit contenir exactement 12 caractères.";
                return false;
            }

            if (!this.newStock.name.trim()) {
                this.error = "Le nom de l'entreprise est obligatoire.";
                return false;
            }
            if (this.newStock.name.trim().length > 100) {
                this.error = "Le nom ne peut pas dépasser 100 caractères.";
                return false;
            }

            const price = parseInt(this.newStock.price, 10);
            if (isNaN(price) || price <= 0) {
                this.error = "Le prix doit être supérieur à 0.";
                return false;
            }

            if (!this.newStock.updatedAt) {
                this.error = "La date de relevé est obligatoire.";
                return false;
            }

            return true;
        },

        formatDateForBackend(dateTimeLocal) {
            // "2025-12-05T10:30" -> "2025-12-05T10:30:00"
            return dateTimeLocal + ':00';
        },

        formatPrice(cents) {
            const euros = cents / 100;
            return new Intl.NumberFormat('fr-FR', {
                style: 'currency',
                currency: 'EUR'
            }).format(euros);
        },

        formatDate(dateString) {
            try {
                const date = new Date(dateString);
                return new Intl.DateTimeFormat('fr-FR', {
                    year: 'numeric',
                    month: '2-digit',
                    day: '2-digit',
                    hour: '2-digit',
                    minute: '2-digit'
                }).format(date);
            } catch (e) {
                return dateString;
            }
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