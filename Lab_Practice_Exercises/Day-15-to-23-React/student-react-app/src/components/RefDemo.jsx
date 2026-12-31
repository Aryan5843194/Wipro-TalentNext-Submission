import { useRef, useState } from 'react';

// Day 18 - useRef: focus an input, read its value without state,
// and change a DOM element directly.
function RefDemo() {
  const inputRef = useRef(null);
  const boxRef = useRef(null);
  const [readValue, setReadValue] = useState('');

  const focusInput = () => inputRef.current.focus();
  const readInput = () => setReadValue(inputRef.current.value);

  const changeBox = () => {
    // Direct DOM access through a ref.
    boxRef.current.style.background = '#e0e7ff';
    boxRef.current.textContent = 'This box was changed using useRef.';
  };

  return (
    <section className="card demo-card">
      <h3>useRef Demo</h3>
      <label>
        Uncontrolled input
        <input ref={inputRef} type="text" placeholder="Type something here" />
      </label>
      <div className="button-row">
        <button type="button" onClick={focusInput}>Focus Input</button>
        <button type="button" className="secondary" onClick={readInput}>Read Value</button>
        <button type="button" className="secondary" onClick={changeBox}>Change Box</button>
      </div>
      {readValue && <p>Value read from ref: <strong>{readValue}</strong></p>}
      <div ref={boxRef} className="ref-box">Original box text.</div>
    </section>
  );
}

export default RefDemo;
