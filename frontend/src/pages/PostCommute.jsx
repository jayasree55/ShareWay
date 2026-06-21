import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useAuth } from '../api/AuthContext.jsx'
import { api } from '../api/client.js'

const initialForm = {
  role: 'DRIVER',
  startLocationName: '',
  startLat: '',
  startLng: '',
  endLocationName: '',
  endLat: '',
  endLng: '',
  departureStart: '08:00',
  departureEnd: '08:30',
  seatsAvailable: 3,
}

export default function PostCommute() {
  const { user } = useAuth()
  const navigate = useNavigate()
  const [form, setForm] = useState(initialForm)
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(false)

  function update(field) {
    return (e) => setForm((f) => ({ ...f, [field]: e.target.value }))
  }

  async function handleSubmit(e) {
    e.preventDefault()
    setError('')
    setLoading(true)
    try {
      await api.createCommute({
        userId: user.id,
        role: form.role,
        startLocationName: form.startLocationName,
        startLat: parseFloat(form.startLat),
        startLng: parseFloat(form.startLng),
        endLocationName: form.endLocationName,
        endLat: parseFloat(form.endLat),
        endLng: parseFloat(form.endLng),
        departureStart: form.departureStart,
        departureEnd: form.departureEnd,
        seatsAvailable: form.role === 'DRIVER' ? Number(form.seatsAvailable) : null,
      })
      navigate('/dashboard')
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="container narrow">
      <h1>Post a commute</h1>
      <p className="muted">Tell ShareWay your route and time window — we'll find people heading the same way.</p>

      <div className="route-divider" />

      <form onSubmit={handleSubmit} className="card-form">
        <label className="field">
          <span>I am a…</span>
          <select value={form.role} onChange={update('role')}>
            <option value="DRIVER">Driver (offering a ride)</option>
            <option value="RIDER">Rider (looking for a ride)</option>
          </select>
        </label>

        <label className="field">
          <span>Start location name</span>
          <input
            value={form.startLocationName}
            onChange={update('startLocationName')}
            required
            placeholder="e.g. Andheri East"
          />
        </label>
        <div className="field-row">
          <label className="field">
            <span>Start latitude</span>
            <input
              type="number"
              step="any"
              value={form.startLat}
              onChange={update('startLat')}
              required
              placeholder="19.1197"
            />
          </label>
          <label className="field">
            <span>Start longitude</span>
            <input
              type="number"
              step="any"
              value={form.startLng}
              onChange={update('startLng')}
              required
              placeholder="72.8468"
            />
          </label>
        </div>

        <label className="field">
          <span>Destination name</span>
          <input
            value={form.endLocationName}
            onChange={update('endLocationName')}
            required
            placeholder="e.g. BKC"
          />
        </label>
        <div className="field-row">
          <label className="field">
            <span>Destination latitude</span>
            <input
              type="number"
              step="any"
              value={form.endLat}
              onChange={update('endLat')}
              required
              placeholder="19.0660"
            />
          </label>
          <label className="field">
            <span>Destination longitude</span>
            <input
              type="number"
              step="any"
              value={form.endLng}
              onChange={update('endLng')}
              required
              placeholder="72.8679"
            />
          </label>
        </div>

        <div className="field-row">
          <label className="field">
            <span>Earliest departure</span>
            <input type="time" value={form.departureStart} onChange={update('departureStart')} required />
          </label>
          <label className="field">
            <span>Latest departure</span>
            <input type="time" value={form.departureEnd} onChange={update('departureEnd')} required />
          </label>
        </div>

        {form.role === 'DRIVER' && (
          <label className="field">
            <span>Seats available</span>
            <input
              type="number"
              min="1"
              value={form.seatsAvailable}
              onChange={update('seatsAvailable')}
              required
            />
          </label>
        )}

        {error && <p className="form-error">{error}</p>}

        <button className="btn btn-primary" type="submit" disabled={loading}>
          {loading ? 'Posting…' : 'Post commute'}
        </button>
      </form>

      <p className="hint">
        Tip: don't have exact coordinates handy? Search "[place name] latitude longitude" and copy the numbers in —
        they just need to be roughly right for matching to work.
      </p>
    </div>
  )
}
