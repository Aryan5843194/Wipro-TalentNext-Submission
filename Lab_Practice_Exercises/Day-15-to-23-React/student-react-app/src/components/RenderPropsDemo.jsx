import { useState } from 'react';

// Day 20 - Render Props pattern.
// StudentProvider holds the logic (search state) and calls
// children as a function, passing the data to whoever renders it.
function StudentProvider({ students, children }) {
  const [searchText, setSearchText] = useState('');
  const filtered = students.filter((student) =>
    student.name.toLowerCase().includes(searchText.toLowerCase())
  );

  return children({ searchText, setSearchText, filtered });
}

function RenderPropsDemo({ students }) {
  return (
    <section className="card demo-card wide">
      <h3>Render Props Example</h3>
      <StudentProvider students={students}>
        {({ searchText, setSearchText, filtered }) => (
          <>
            <input
              type="text"
              placeholder="Search students (render props)"
              value={searchText}
              onChange={(event) => setSearchText(event.target.value)}
            />
            <ul className="simple-list">
              {filtered.map((student) => (
                <li key={student.id}>
                  {student.name} — {student.department} — {student.marks} marks
                </li>
              ))}
            </ul>
            {filtered.length === 0 && <p className="empty-state">No matching student.</p>}
          </>
        )}
      </StudentProvider>
      <div className="note-box">
        <h4>HOC vs Render Props</h4>
        <p>
          <strong>HOC:</strong> a function takes a component and returns a new
          component with extra behaviour (example: withLogger). Good for
          adding the same behaviour to many components.
        </p>
        <p>
          <strong>Render Props:</strong> a component shares its logic by
          calling a function passed as a prop/child. The parent decides how
          the data looks, so it is more flexible for rendering.
        </p>
        <p>
          In modern React, custom hooks are also used for sharing logic, but
          HOC and render props are still common in existing projects.
        </p>
      </div>
    </section>
  );
}

export default RenderPropsDemo;
