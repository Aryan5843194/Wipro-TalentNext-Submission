import { Navigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

// Day 21 - Protected route: only logged-in users can open the page.
// Others are redirected to the login page.
function ProtectedRoute({ children }) {
  const { user } = useAuth();
  if (!user) return <Navigate to="/login" replace />;
  return children;
}

export default ProtectedRoute;
