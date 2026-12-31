// Day 16/17 - Details component. All values come from props,
// so the same component works for any student.
function StudentDetails({ id, name, department, marks, email, roll }) {
  return (
    <section className="card details-card">
      <div className="avatar large" aria-hidden="true">{name.charAt(0)}</div>
      <h2>{name}</h2>
      <dl className="details-list">
        <div><dt>Student ID</dt><dd>{id}</dd></div>
        {roll && <div><dt>Roll Number</dt><dd>{roll}</dd></div>}
        <div><dt>Department</dt><dd>{department}</dd></div>
        <div><dt>Marks</dt><dd>{marks} / 100</dd></div>
        <div><dt>Result</dt><dd>{marks >= 40 ? 'Pass' : 'Fail'}</dd></div>
        {email && <div><dt>Email</dt><dd>{email}</dd></div>}
      </dl>
    </section>
  );
}

export default StudentDetails;
