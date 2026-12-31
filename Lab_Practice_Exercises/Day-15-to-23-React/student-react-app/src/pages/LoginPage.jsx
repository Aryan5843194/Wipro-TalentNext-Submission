import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

// Day 21 - Login page. It stores the user in AuthContext,
// then navigates to the protected dashboard.
function LoginPage() {
  const [name, setName] = useState('Aryan Singh');
  const { login } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = (event) => {
    event.preventDefault();
    login(name.trim());
    navigate('/dashboard');
  };

  return (
    <section className="card auth-card">
      <p className="eyebrow">Protected route demo</p>
      <h1>Login</h1>
      <p>Enter your name to open the dashboard. This is a practice login, so no password is checked.</p>
      <form onSubmit={handleSubmit}>
        <label>
          Name
          <input value={name} onChange={(event) => setName(event.target.value)} required />
        </label>
        <button type="submit">Login and Open Dashboard</button>
      </form>
    </section>
  );
}

export default LoginPage;
