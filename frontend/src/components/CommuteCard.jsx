export default function CommuteCard({ commute, footer }) {
  return (
    <div className="commute-card">
      <div className="commute-card-top">
        <span className={`role-pill role-${commute.role.toLowerCase()}`}>{commute.role}</span>
        <span className="time-pill">
          {commute.departureStart?.slice(0, 5)} – {commute.departureEnd?.slice(0, 5)}
        </span>
      </div>

      <div className="route-line">
        <div className="route-point">
          <span className="dot dot-start" />
          <span>{commute.startLocationName}</span>
        </div>
        <div className="route-track" />
        <div className="route-point">
          <span className="dot dot-end" />
          <span>{commute.endLocationName}</span>
        </div>
      </div>

      <div className="commute-card-meta">
        <span>{commute.user?.name}</span>
        {commute.role === 'DRIVER' && commute.seatsAvailable != null && (
          <span>{commute.seatsAvailable} seat(s) available</span>
        )}
      </div>

      {footer && <div className="commute-card-footer">{footer}</div>}
    </div>
  )
}
