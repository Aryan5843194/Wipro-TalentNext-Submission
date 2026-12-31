// Day 15 - First React component.
// It shows my student information using JSX.
function Welcome() {
  const student = {
    name: 'Aryan Singh',
    roll: '2300030048',
    department: 'Computer Science and Engineering',
    university: 'KL University',
    program: 'Wipro TalentNext Full Stack Practice',
  };

  return (
    <section className="hero card">
      <p className="eyebrow">Welcome to React</p>
      <h1>Hello, I am {student.name}</h1>
      <p className="hero-text">
        This is my React practice application. I built it step by step while
        learning components, props, state, forms, routing and backend
        integration.
      </p>
      <div className="info-grid">
        <div><span>Roll Number</span><strong>{student.roll}</strong></div>
        <div><span>Department</span><strong>{student.department}</strong></div>
        <div><span>University</span><strong>{student.university}</strong></div>
        <div><span>Program</span><strong>{student.program}</strong></div>
      </div>
    </section>
  );
}

export default Welcome;
