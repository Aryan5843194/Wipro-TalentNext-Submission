// Day 20 - Simple course list. It is wrapped by the withLogger HOC
// on the Practice page to show that one HOC can be reused.
function CourseList({ courses }) {
  return (
    <div className="card-grid">
      {courses.map((course) => (
        <article className="course-card" key={course.id}>
          <span className="badge">{course.level}</span>
          <h3>{course.name}</h3>
          <p>Course ID: {course.id}</p>
          <p>Duration: {course.duration}</p>
        </article>
      ))}
    </div>
  );
}

export default CourseList;
