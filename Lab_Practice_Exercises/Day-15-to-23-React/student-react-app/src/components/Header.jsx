import { NavLink, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

// Day 16 + Day 21 - Header component with React Router navigation.
function Header() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <header className="site-header">
      <NavLink to="/" className="brand">
        <span className="brand-mark">S</span>
        <span>Student React App<small>Aryan Singh · 2300030048</small></span>
      </NavLink>
      <nav className="main-nav" aria-label="Main navigation">
        <NavLink to="/" end>Home</NavLink>
        <NavLink to="/students">Students</NavLink>
        <NavLink to="/courses">Courses</NavLink>
        <NavLink to="/practice">Practice</NavLink>
        <NavLink to="/backend">Backend</NavLink>
        <NavLink to="/about">About</NavLink>
        {user ? (
          <>
            <NavLink to="/dashboard">Dashboard</NavLink>
            <button type="button" className="nav-button" onClick={handleLogout}>
              Logout ({user.name})
            </button>
          </>
        ) : (
          <NavLink to="/login" className="nav-cta">Login</NavLink>
        )}
      </nav>
    </header>
  );
}

export default Header;
