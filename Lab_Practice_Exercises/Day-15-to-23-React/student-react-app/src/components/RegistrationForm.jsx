import { useRef, useState } from 'react';

const departments = ['CSE', 'ECE', 'IT', 'MECH', 'EEE'];

// Day 19 - Controlled form: every input value is stored in React state.
// Validation runs on submit and the submitted details are displayed.
export function ControlledRegistrationForm() {
  const [form, setForm] = useState({
    name: '', roll: '', email: '', department: '', gender: '',
  });
  const [errors, setErrors] = useState({});
  const [submitted, setSubmitted] = useState(null);

  const handleChange = (event) => {
    setForm({ ...form, [event.target.name]: event.target.value });
  };

  const validate = () => {
    const newErrors = {};
    if (!form.name.trim()) newErrors.name = 'Name is required.';
    if (!/^\d{10}$/.test(form.roll)) newErrors.roll = 'Roll number must be 10 digits.';
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email)) newErrors.email = 'Enter a valid email.';
    if (!form.department) newErrors.department = 'Select a department.';
    if (!form.gender) newErrors.gender = 'Select gender.';
    return newErrors;
  };

  const handleSubmit = (event) => {
    event.preventDefault();
    const validationErrors = validate();
    setErrors(validationErrors);
    if (Object.keys(validationErrors).length === 0) {
      setSubmitted(form);
    } else {
      setSubmitted(null);
    }
  };

  return (
    <section className="card demo-card wide">
      <h3>Student Registration (Controlled Form)</h3>
      <form onSubmit={handleSubmit} noValidate>
        <div className="form-grid">
          <label>Full Name
            <input name="name" value={form.name} onChange={handleChange} placeholder="Aryan Singh" />
            {errors.name && <span className="error">{errors.name}</span>}
          </label>
          <label>Roll Number
            <input name="roll" value={form.roll} onChange={handleChange} placeholder="2300030048" />
            {errors.roll && <span className="error">{errors.roll}</span>}
          </label>
          <label>Email
            <input name="email" type="email" value={form.email} onChange={handleChange} placeholder="name@student.edu" />
            {errors.email && <span className="error">{errors.email}</span>}
          </label>
          <label>Department
            <select name="department" value={form.department} onChange={handleChange}>
              <option value="">Select department</option>
              {departments.map((dept) => <option key={dept} value={dept}>{dept}</option>)}
            </select>
            {errors.department && <span className="error">{errors.department}</span>}
          </label>
        </div>
        <fieldset className="radio-group">
          <legend>Gender</legend>
          {['Male', 'Female', 'Other'].map((option) => (
            <label key={option} className="radio-label">
              <input
                type="radio" name="gender" value={option}
                checked={form.gender === option} onChange={handleChange}
              /> {option}
            </label>
          ))}
          {errors.gender && <span className="error">{errors.gender}</span>}
        </fieldset>
        <button type="submit">Register</button>
      </form>
      {submitted && (
        <div className="result-box success-box">
          <h4>Registration Successful</h4>
          <p>Name: <strong>{submitted.name}</strong></p>
          <p>Roll Number: <strong>{submitted.roll}</strong></p>
          <p>Email: <strong>{submitted.email}</strong></p>
          <p>Department: <strong>{submitted.department}</strong></p>
          <p>Gender: <strong>{submitted.gender}</strong></p>
        </div>
      )}
    </section>
  );
}

// Day 19 - Uncontrolled form: values are read from refs only on submit.
// React does not store every keystroke in state here.
export function UncontrolledRegistrationForm() {
  const nameRef = useRef(null);
  const rollRef = useRef(null);
  const emailRef = useRef(null);
  const departmentRef = useRef(null);
  const [submitted, setSubmitted] = useState(null);
  const [error, setError] = useState('');

  const handleSubmit = (event) => {
    event.preventDefault();
    const values = {
      name: nameRef.current.value.trim(),
      roll: rollRef.current.value.trim(),
      email: emailRef.current.value.trim(),
      department: departmentRef.current.value,
    };
    if (!values.name || !values.roll || !values.email || !values.department) {
      setError('Please fill all fields.');
      setSubmitted(null);
      return;
    }
    setError('');
    setSubmitted(values);
  };

  return (
    <section className="card demo-card wide">
      <h3>Student Registration (Uncontrolled Form)</h3>
      <form onSubmit={handleSubmit}>
        <div className="form-grid">
          <label>Full Name<input ref={nameRef} placeholder="Aryan Singh" /></label>
          <label>Roll Number<input ref={rollRef} placeholder="2300030048" /></label>
          <label>Email<input ref={emailRef} type="email" placeholder="name@student.edu" /></label>
          <label>Department
            <select ref={departmentRef} defaultValue="">
              <option value="">Select department</option>
              {departments.map((dept) => <option key={dept} value={dept}>{dept}</option>)}
            </select>
          </label>
        </div>
        {error && <p className="error">{error}</p>}
        <button type="submit">Register</button>
      </form>
      {submitted && (
        <div className="result-box success-box">
          <h4>Submitted Details (read from refs)</h4>
          <p>{submitted.name} · {submitted.roll} · {submitted.email} · {submitted.department}</p>
        </div>
      )}
    </section>
  );
}
