import { Link } from 'react-router-dom';
import Welcome from '../components/Welcome.jsx';
import StudentList from '../components/StudentList.jsx';
import { useAppContext } from '../context/AppContext.jsx';

// Day 21 - Home page (route: /)
function HomePage() {
  const { students, theme, toggleTheme } = useAppContext();

  return (
    <>
      <Welcome />
      <section className="section-head">
        <div>
          <h2>Student Records</h2>
          <p>Five sample students rendered with reusable components and props.</p>
        </div>
        <button type="button" className="secondary" onClick={toggleTheme}>
          Theme: {theme} (Context API)
        </button>
      </section>
      <StudentList students={students} />
      <section className="card cta-card">
        <h2>Continue Practising</h2>
        <p>Try the counter, forms, HOC, render props and lifecycle demos.</p>
        <Link className="button-link" to="/practice">Open Practice Page</Link>
      </section>
    </>
  );
}

export default HomePage;
