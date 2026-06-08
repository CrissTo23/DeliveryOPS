import { Navigate } from 'react-router-dom';
import { useSelector } from 'react-redux';

function RoleRoute({ children, allowedRoles }) {
  const roles = useSelector((state) => state.auth.roles);

  const hasAccess = allowedRoles.some((role) => roles.includes(role));

  if (!hasAccess) {
    return <Navigate to="/deliveries" replace />;
  }

  return children;
}

export default RoleRoute;
