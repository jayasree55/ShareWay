const API_BASE = 'http://localhost:8080/api'

async function request(path, options = {}) {
  const res = await fetch(`${API_BASE}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  })
  const data = await res.json().catch(() => null)
  if (!res.ok) {
    throw new Error(data?.error || 'Something went wrong. Is the backend running on port 8080?')
  }
  return data
}

export const api = {
  register: (payload) => request('/auth/register', { method: 'POST', body: JSON.stringify(payload) }),
  login: (payload) => request('/auth/login', { method: 'POST', body: JSON.stringify(payload) }),

  createCommute: (payload) => request('/commutes', { method: 'POST', body: JSON.stringify(payload) }),
  getUserCommutes: (userId) => request(`/commutes/user/${userId}`),
  getMatches: (commuteId) => request(`/commutes/${commuteId}/matches`),

  sendRequest: (payload) => request('/match-requests', { method: 'POST', body: JSON.stringify(payload) }),
  acceptRequest: (id) => request(`/match-requests/${id}/accept`, { method: 'PUT' }),
  rejectRequest: (id) => request(`/match-requests/${id}/reject`, { method: 'PUT' }),
  getReceivedRequests: (userId) => request(`/match-requests/received/${userId}`),
  getSentRequests: (userId) => request(`/match-requests/sent/${userId}`),
}
