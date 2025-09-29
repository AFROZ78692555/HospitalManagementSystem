const API_BASE = import.meta.env.VITE_API_BASE || 'http://localhost:8080';
async function api(path, options = {}) {
  const token = localStorage.getItem('token');
  const headers = { 'Content-Type': 'application/json', ...(options.headers || {}) };
  if (token) headers['Authorization'] = `Bearer ${token}`;
  const res = await fetch(`${API_BASE}${path}`, { ...options, headers });
  if (!res.ok) throw new Error(await res.text());
  return res.json();
}
export async function signup(payload) {
  const r = await api('/api/auth/signup', { method: 'POST', body: JSON.stringify(payload) });
  localStorage.setItem('token', r.data.token); return r;
}
export async function login(payload) {
  const r = await api('/api/auth/login', { method: 'POST', body: JSON.stringify(payload) });
  localStorage.setItem('token', r.data.token); return r;
}
export async function me() { return api('/api/users/me'); }
export function logout() { localStorage.removeItem('token'); }
