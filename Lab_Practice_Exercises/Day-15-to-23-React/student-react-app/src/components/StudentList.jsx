import StudentCard from './StudentCard.jsx';

// Day 16/17 - List component. It receives the students array as a prop
// and renders one StudentCard for every student using map().
function StudentList({ students }) {
  if (!students || students.length === 0) {
    return <p className="empty-state">No students found. Try a different search.</p>;
  }

  return (
    <div className="card-grid">
      {students.map((student) => (
        <StudentCard
          key={student.id}
          id={student.id}
          name={student.name}
          department={student.department}
          marks={student.marks}
        />
      ))}
    </div>
  );
}

export default StudentList;
