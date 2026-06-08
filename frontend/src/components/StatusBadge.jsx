const statusColors = {
  CREATED: 'secondary',
  ASSIGNED: 'info',
  IN_PROGRESS: 'warning',
  COMPLETED: 'success',
  CANCELLED: 'danger',
  AVAILABLE: 'success',
  IN_USE: 'warning',
  MAINTENANCE: 'danger',
};

function StatusBadge({ status }) {
  const color = statusColors[status] || 'secondary';
  return <span className={`badge bg-${color}`}>{status}</span>;
}

export default StatusBadge;
