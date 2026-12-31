import { useState } from 'react';

// Day 17 - Marks calculator. Three subject marks are stored in state.
// Total, average and pass/fail are calculated from that state.
function MarksCalculator() {
  const [marks, setMarks] = useState({ java: 88, react: 92, dbms: 84 });

  const handleChange = (event) => {
    const { name, value } = event.target;
    setMarks({ ...marks, [name]: Number(value) || 0 });
  };

  const total = marks.java + marks.react + marks.dbms;
  const average = (total / 3).toFixed(2);
  const result = marks.java >= 40 && marks.react >= 40 && marks.dbms >= 40 ? 'Pass' : 'Fail';

  return (
    <section className="card demo-card">
      <h3>Marks Calculator (state)</h3>
      <div className="form-grid">
        <label>Java<input type="number" name="java" min="0" max="100" value={marks.java} onChange={handleChange} /></label>
        <label>React<input type="number" name="react" min="0" max="100" value={marks.react} onChange={handleChange} /></label>
        <label>DBMS<input type="number" name="dbms" min="0" max="100" value={marks.dbms} onChange={handleChange} /></label>
      </div>
      <div className="result-box">
        <p>Total: <strong>{total} / 300</strong></p>
        <p>Average: <strong>{average}%</strong></p>
        <p>Result: <span className={result === 'Pass' ? 'badge pass' : 'badge fail'}>{result}</span></p>
      </div>
    </section>
  );
}

export default MarksCalculator;
