import { Link } from 'react-router-dom';
import { useSelector } from 'react-redux';

function HomePage() {
  const { token, roles } = useSelector((state) => state.auth);
  const canSeeDashboard = roles.includes('ADMIN') || roles.includes('DISPATCHER');

  return (
    <div className="text-center py-5">
      <h1 className="mb-3">DeliveryOps Lite</h1>
      <p className="lead text-muted mb-4">
        Simple platform to manage deliveries, drivers and vehicles.
      </p>
      {token ? (
        canSeeDashboard ? (
          <Link to="/dashboard" className="btn btn-primary">Go to Dashboard</Link>
        ) : (
          <Link to="/deliveries" className="btn btn-primary">My Deliveries</Link>
        )
      ) : (
        <Link to="/login" className="btn btn-primary">Login</Link>
      )}
    </div>
  );
}

export default HomePage;
