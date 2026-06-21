import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../api/AuthContext.jsx'

export default function Navbar() {
  const { user, setUser } = useAuth()
  const navigate = useNavigate()

  function handleLogout() {
    setUser(null)
    navigate('/')
  }

  return (
    <header className="navbar">
      <div className="navbar-inner">
        <Link to="/dashboard" className="brand">
          <span className="brand-mark">●╌╌╌●</span>
          ShareWay
        </Link>
        <nav className="nav-links">
          <Link to="/dashboard">Dashboard</Link>
          <Link to="/post">Post a commute</Link>
          <Link to="/requests">Requests</Link>
        </nav>
        <div className="nav-user">
          <span className="nav-user-name">{user?.name}</span>
          <button className="btn btn-ghost btn-small" onClick={handleLogout} type="button">
            Log out
          </button>
        </div>
      </div>
    </header>
  )
}
