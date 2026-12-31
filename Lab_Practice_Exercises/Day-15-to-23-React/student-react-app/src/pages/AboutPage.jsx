// Day 21 - About page (route: /about)
function AboutPage() {
  return (
    <section className="card about-card">
      <p className="eyebrow">About this project</p>
      <h1>Student React App</h1>
      <p>
        I am <strong>Aryan Singh</strong> (2300030048), a B.Tech CSE student at
        KL University. I created this application during my Wipro TalentNext
        full stack lab practice to learn React step by step.
      </p>
      <h2>Topics covered</h2>
      <ul className="simple-list">
        <li>Components, JSX and props</li>
        <li>State with useState and events</li>
        <li>Refs, lifecycle methods and useEffect</li>
        <li>Controlled and uncontrolled forms with validation</li>
        <li>Higher Order Components and render props</li>
        <li>Context API, AuthContext and React Router</li>
        <li>Nested and dynamic routing, protected routes</li>
        <li>Backend integration using fetch and REST APIs</li>
      </ul>
    </section>
  );
}

export default AboutPage;
