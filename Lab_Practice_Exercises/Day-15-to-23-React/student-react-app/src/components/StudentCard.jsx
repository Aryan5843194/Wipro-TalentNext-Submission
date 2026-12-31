import { Link } from 'react-router-dom';

// Day 16/17 - Reusable card component.
// It receives id, name, department and marks through props.
function StudentCard({ id, name, department, marks }) {
  const result = marks >= 40 ? 'Pass' : 'Fail';

  return (
    <article className="student-card">
      <div className="avatar" aria-hidden="true">{name.charAt(0)}</div>
      <div className="student-card-body">
        <h3>{name}</h3>
        <p>ID: {id} · Department: {department}</p>
        <div className="marks-row">
          <span>Marks: <strong>{marks}/100</strong></span>
          <span className={result === 'Pass' ? 'badge pass' : 'badge fail'}>{result}</span>
        </div>
        <div className="progress" aria-label={`Marks ${marks} out of 100`}>
          <span style={{ width: `${marks}%` }} />
        </div>
        <Link className="text-link" to={`/students/${id}`}>View details →</Link>
      </div>
    </article>
  );
}

export default StudentCard;
