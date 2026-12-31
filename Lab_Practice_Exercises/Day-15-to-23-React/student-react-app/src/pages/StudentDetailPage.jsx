import { Link, useParams } from 'react-router-dom';
import StudentDetails from '../components/StudentDetails.jsx';
import { useAppContext } from '../context/AppContext.jsx';

// Day 22 - Dynamic route page (route: /students/:id).
// useParams() reads the id from the URL.
function StudentDetailPage() {
  const { id } = useParams();
  const { students } = useAppContext();
  const student = students.find((item) => item.id === Number(id));

  if (!student) {
    return (
      <section className="card">
        <h2>Student not found</h2>
        <p>No student exists with ID {id}.</p>
        <Link className="text-link" to="/students">← Back to students</Link>
      </section>
    );
  }

  return (
    <section className="detail-wrap">
      <Link className="text-link" to="/students">← Back to students</Link>
      <StudentDetails {...student} />
    </section>
  );
}

export default StudentDetailPage;
