// All backend calls go through this file.
// Backend runs on http://localhost:8080 (Spring Boot), frontend on http://localhost:5173 (Vite).
const BASE_URL = 'http://localhost:8080/api';

async function request(path, options = {}) {
  const response = await fetch(BASE_URL + path, {
    headers: { 'Content-Type': 'application/json' },
    ...options
  });
  if (!response.ok) {
    let message = 'Request failed with status ' + response.status;
    try {
      const error = await response.json();
      if (error.message) message = error.message;
    } catch (e) {
      // keep default message
    }
    throw new Error(message);
  }
  if (response.status === 204) return null;
  return response.json();
}

const post = (path, body) => request(path, { method: 'POST', body: JSON.stringify(body) });

export const api = {
  dashboard: () => request('/dashboard'),
  customers: () => request('/customers'),
  createCustomer: (body) => post('/customers', body),
  accounts: () => request('/accounts'),
  createAccount: (body) => post('/accounts', body),
  deposit: (accountId, body) => post(`/accounts/${accountId}/deposit`, body),
  withdraw: (accountId, body) => post(`/accounts/${accountId}/withdraw`, body),
  transfer: (body) => post('/accounts/transfer', body),
  transactions: () => request('/transactions'),
  loans: () => request('/loans'),
  applyLoan: (body) => post('/loans', body),
  calculateEmi: (body) => post('/loans/calculate-emi', body),
  payEmi: (loanId) => post(`/loans/${loanId}/pay-emi`, {}),
  cards: () => request('/cards'),
  createCard: (body) => post('/cards', body),
  toggleFreeze: (cardId) => request(`/cards/${cardId}/freeze`, { method: 'PATCH' }),
  budgets: () => request('/budgets'),
  createBudget: (body) => post('/budgets', body),
  goals: () => request('/goals'),
  createGoal: (body) => post('/goals', body),
  addToGoal: (goalId, amount) => post(`/goals/${goalId}/add`, { amount })
};

export const formatRupees = (value) =>
  '₹' + Number(value || 0).toLocaleString('en-IN', { maximumFractionDigits: 2 });
