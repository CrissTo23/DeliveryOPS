import { Link, useNavigate } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { logout } from '../store/authSlice';

function Navbar() {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { user, roles, token } = useSelector((state) => state.auth);

  const isAdmin = roles.includes('ADMIN');
  const isDispatcher = roles.includes('DISPATCHER');
  const isDriver = roles.includes('DRIVER');

  const handleLogout = () => {
    dispatch(logout());
    navigate('/login');
  };

  return (
    <nav className="navbar navbar-expand-lg navbar-light bg-white border-bottom mb-4">
      <div className="container">
        <Link className="navbar-brand fw-bold" to="/">DeliveryOps Lite</Link>
        <div className="navbar-nav ms-auto align-items-center gap-3">
          {token && (
            <>
              {(isAdmin || isDispatcher) && (
                <Link className="nav-link" to="/dashboard">Dashboard</Link>
              )}
              <Link className="nav-link" to="/deliveries">
                {isDriver && !isAdmin && !isDispatcher ? 'My Deliveries' : 'Deliveries'}
              </Link>
              {(isAdmin || isDispatcher) && (
                <>
                  <Link className="nav-link" to="/drivers">Drivers</Link>
                  <Link className="nav-link" to="/vehicles">Vehicles</Link>
                </>
              )}
              <Link className="nav-link" to="/profile">Profile</Link>
              <span className="text-muted small">{user?.firstName}</span>
              <button className="btn btn-outline-secondary btn-sm" onClick={handleLogout}>
                Logout
              </button>
            </>
          )}
          {!token && <Link className="nav-link" to="/login">Login</Link>}
        </div>
      </div>
    </nav>
  );
}

export default Navbar;
