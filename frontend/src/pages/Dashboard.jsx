import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { useAuth } from '../api/AuthContext.jsx'
import { api } from '../api/client.js'
import CommuteCard from '../components/CommuteCard.jsx'

export default function Dashboard() {
  const { user } = useAuth()
  const [commutes, setCommutes] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    load()
  }, [])

  async function load() {
    setLoading(true)
    try {
      const data = await api.getUserCommutes(user.id)
      setCommutes(data)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="container">
      <div className="page-header">
        <div>
          <h1>Your commutes</h1>
          <p className="muted">Routes you've posted as a driver or rider.</p>
        </div>
        <Link to="/post" className="btn btn-primary">
          + Post a commute
        </Link>
      </div>

      <div className="route-divider" />

      {loading && <p className="muted">Loading…</p>}
      {error && <p className="form-error">{error}</p>}

      {!loading && commutes.length === 0 && (
        <div className="empty-state">
          <p>You haven't posted a commute yet.</p>
          <Link to="/post" className="btn btn-primary">
            Post your first commute
          </Link>
        </div>
      )}

      <div className="card-grid">
        {commutes.map((c) => (
          <CommuteCard
            key={c.id}
            commute={c}
            footer={
              <Link to={`/commute/${c.id}/matches`} className="btn btn-secondary">
                Find matches
              </Link>
            }
          />
        ))}
      </div>
    </div>
  )
}
