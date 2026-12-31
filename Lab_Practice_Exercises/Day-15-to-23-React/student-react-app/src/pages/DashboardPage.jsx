import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';
import { useAppContext } from '../context/AppContext.jsx';

// Day 21 - Dashboard. This page is protected: it opens only after login.
function DashboardPage() {
  const { user } = useAuth();
  const { students, courses } = useAppContext();
  const average = (students.reduce((sum, s) => sum + s.marks, 0) / students.length).toFixed(1);

  return (
    <>
      <section className="page-head">
        <h1>Welcome, {user?.name}</h1>
        <p>You are logged in, so this protected dashboard is visible.</p>
      </section>
      <div className="stats-grid">
        <div className="card stat"><span>Total Students</span><strong>{students.length}</strong></div>
        <div className="card stat"><span>Total Courses</span><strong>{courses.length}</strong></div>
        <div className="card stat"><span>Average Marks</span><strong>{average}</strong></div>
        <div className="card stat"><span>Roll Number</span><strong>{user?.roll}</strong></div>
      </div>
      <section className="card cta-card">
        <h2>Quick Links</h2>
        <div className="button-row">
          <Link className="button-link" to="/students">Students</Link>
          <Link className="button-link secondary-link" to="/backend">Backend Students</Link>
        </div>
      </section>
    </>
  );
}

export default DashboardPage;
