import { useState } from 'react';

// Day 18 - Events: onClick, onChange and onSubmit.
function EventsDemo() {
  const [message, setMessage] = useState('No button clicked yet.');
  const [name, setName] = useState('');
  const [submittedName, setSubmittedName] = useState('');

  const handleSubmit = (event) => {
    event.preventDefault(); // stop the page from reloading
    setSubmittedName(name);
  };

  return (
    <section className="card demo-card">
      <h3>Events (onClick, onChange, onSubmit)</h3>
      <button type="button" onClick={() => setMessage('Button clicked successfully!')}>
        Click Me
      </button>
      <p>{message}</p>
      <form onSubmit={handleSubmit} className="inline-form">
        <label>
          Your name
          <input
            type="text"
            value={name}
            placeholder="Type your name"
            onChange={(event) => setName(event.target.value)}
          />
        </label>
        <button type="submit">Submit</button>
      </form>
      <p>Live typing (onChange): <strong>{name || '—'}</strong></p>
      {submittedName && <p className="success">Submitted name: {submittedName}</p>}
    </section>
  );
}

export default EventsDemo;
