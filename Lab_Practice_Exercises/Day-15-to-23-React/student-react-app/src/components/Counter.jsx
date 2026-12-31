import { useState } from 'react';

// Day 17 - Counter using useState. Changing state re-renders the UI.
function Counter() {
  const [count, setCount] = useState(0);

  return (
    <section className="card demo-card">
      <h3>Counter (useState)</h3>
      <p className="big-number">{count}</p>
      <div className="button-row">
        <button type="button" onClick={() => setCount(count - 1)}>− Decrease</button>
        <button type="button" className="secondary" onClick={() => setCount(0)}>Reset</button>
        <button type="button" onClick={() => setCount(count + 1)}>+ Increase</button>
      </div>
    </section>
  );
}

export default Counter;
