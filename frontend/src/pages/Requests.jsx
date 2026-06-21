import { useEffect, useState } from 'react'
import { useAuth } from '../api/AuthContext.jsx'
import { api } from '../api/client.js'

export default function Requests() {
  const { user } = useAuth()
  const [received, setReceived] = useState([])
  const [sent, setSent] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    load()
  }, [])

  async function load() {
    setLoading(true)
    setError('')
    try {
      const [r, s] = await Promise.all([api.getReceivedRequests(user.id), api.getSentRequests(user.id)])
      setReceived(r)
      setSent(s)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  async function respond(id, action) {
    try {
      if (action === 'accept') await api.acceptRequest(id)
      else await api.rejectRequest(id)
      load()
    } catch (err) {
      setError(err.message)
    }
  }

  return (
    <div className="container">
      <h1>Ride requests</h1>
      <p className="muted">Requests you've received and sent.</p>

      <div className="route-divider" />

      {error && <p className="form-error">{error}</p>}
      {loading && <p className="muted">Loading…</p>}

      <section className="request-section">
        <h2>Received</h2>
        {!loading && received.length === 0 && <p className="muted">No requests yet.</p>}
        <div className="request-list">
          {received.map((r) => (
            <div key={r.id} className="request-row">
              <div>
                <strong>{r.fromCommute.user.name}</strong> wants to ride with your route (
                {r.toCommute.startLocationName} → {r.toCommute.endLocationName})
              </div>
              <div className="request-actions">
                {r.status === 'PENDING' ? (
                  <>
                    <button className="btn btn-primary btn-small" onClick={() => respond(r.id, 'accept')} type="button">
                      Accept
                    </button>
                    <button className="btn btn-ghost btn-small" onClick={() => respond(r.id, 'reject')} type="button">
                      Decline
                    </button>
                  </>
                ) : (
                  <span className={`status-pill status-${r.status.toLowerCase()}`}>{r.status}</span>
                )}
              </div>
            </div>
          ))}
        </div>
      </section>

      <section className="request-section">
        <h2>Sent</h2>
        {!loading && sent.length === 0 && <p className="muted">You haven't sent any requests.</p>}
        <div className="request-list">
          {sent.map((r) => (
            <div key={r.id} className="request-row">
              <div>
                Request to <strong>{r.toCommute.user.name}</strong> ({r.toCommute.startLocationName} →{' '}
                {r.toCommute.endLocationName})
              </div>
              <span className={`status-pill status-${r.status.toLowerCase()}`}>{r.status}</span>
            </div>
          ))}
        </div>
      </section>
    </div>
  )
}
