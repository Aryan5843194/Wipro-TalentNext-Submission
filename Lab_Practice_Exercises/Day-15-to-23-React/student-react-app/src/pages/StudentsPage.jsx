import { Outlet } from 'react-router-dom';
import StudentSearch from '../components/StudentSearch.jsx';
import { useAppContext } from '../context/AppContext.jsx';

// Day 21/22 - Students page (route: /students).
// The <Outlet /> renders nested routes such as /students/:id.
function StudentsPage() {
  const { students } = useAppContext();

  return (
    <>
      <section className="page-head">
        <h1>Students</h1>
        <p>Search students and click “View details” to open a dynamic route.</p>
      </section>
      <StudentSearch students={students} />
      <Outlet />
    </>
  );
}

export default StudentsPage;
