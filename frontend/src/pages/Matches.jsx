import { useEffect, useState } from 'react'
import { useParams } from 'react-router-dom'
import { api } from '../api/client.js'
import CommuteCard from '../components/CommuteCard.jsx'

export default function Matches() {
  const { id } = useParams()
  const [matches, setMatches] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [sentTo, setSentTo] = useState({})

  useEffect(() => {
    load()
  }, [id])

  async function load() {
    setLoading(true)
    setError('')
    try {
      const data = await api.getMatches(id)
      setMatches(data)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  async function sendRequest(toCommuteId) {
    try {
      await api.sendRequest({ fromCommuteId: Number(id), toCommuteId })
      setSentTo((s) => ({ ...s, [toCommuteId]: true }))
    } catch (err) {
      setError(err.message)
    }
  }

  return (
    <div className="container">
      <div className="page-header">
        <div>
          <h1>Matches</h1>
          <p className="muted">People heading your way, around your time.</p>
        </div>
      </div>

      <div className="route-divider" />

      {loading && <p className="muted">Looking for matches…</p>}
      {error && <p className="form-error">{error}</p>}

      {!loading && matches.length === 0 && (
        <div className="empty-state">
          <p>No matches yet — try widening your time window or check back later.</p>
        </div>
      )}

      <div className="card-grid">
        {matches.map((m) => (
          <CommuteCard
            key={m.id}
            commute={m}
            footer={
              sentTo[m.id] ? (
                <span className="status-pill status-pending">Request sent</span>
              ) : (
                <button className="btn btn-secondary" onClick={() => sendRequest(m.id)} type="button">
                  Send ride request
                </button>
              )
            }
          />
        ))}
      </div>
    </div>
  )
}
