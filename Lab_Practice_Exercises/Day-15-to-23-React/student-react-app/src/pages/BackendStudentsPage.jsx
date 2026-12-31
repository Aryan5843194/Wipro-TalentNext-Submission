import { useEffect, useState } from 'react';

// Day 23 - React + Backend integration.
// All CRUD operations use fetch() against the student REST API.
//
// Direct backend URL (Spring Boot / Node service):
const API_URL = 'http://localhost:8080/students';
//
// Gateway note: in a microservices setup the same page can call the
// API through a gateway instead, for example:
//   http://localhost:8080/api/students   (Spring Cloud Gateway route)
// Only the base URL changes; the fetch code stays the same.

const emptyForm = { name: '', department: 'CSE', marks: '' };

function BackendStudentsPage() {
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [searchText, setSearchText] = useState('');
  const [form, setForm] = useState(emptyForm);
  const [editingId, setEditingId] = useState(null);
  const [message, setMessage] = useState('');

  // READ - GET all students
  const loadStudents = async () => {
    setLoading(true);
    setError('');
    try {
      const response = await fetch(API_URL);
      if (!response.ok) throw new Error(`Server returned ${response.status}`);
      const data = await response.json();
      setStudents(Array.isArray(data) ? data : data.students || []);
    } catch (err) {
      setError(
        'Could not connect to the backend. Start the backend server on ' +
        'port 8080, then click Reload. (' + err.message + ')'
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => { loadStudents(); }, []);

  const handleChange = (event) => {
    setForm({ ...form, [event.target.name]: event.target.value });
  };

  // CREATE (POST) and UPDATE (PUT)
  const handleSubmit = async (event) => {
    event.preventDefault();
    setError('');
    setMessage('');
    const payload = { ...form, marks: Number(form.marks) };
    try {
      const response = await fetch(
        editingId ? `${API_URL}/${editingId}` : API_URL,
        {
          method: editingId ? 'PUT' : 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(payload),
        }
      );
      if (!response.ok) throw new Error(`Server returned ${response.status}`);
      setMessage(editingId ? 'Student updated successfully.' : 'Student added successfully.');
      setForm(emptyForm);
      setEditingId(null);
      loadStudents();
    } catch (err) {
      setError('Save failed. Is the backend running on port 8080? (' + err.message + ')');
    }
  };

  const startEdit = (student) => {
    setEditingId(student.id);
    setForm({ name: student.name, department: student.department, marks: student.marks });
  };

  // DELETE
  const deleteStudent = async (id) => {
    if (!window.confirm('Delete this student?')) return;
    try {
      const response = await fetch(`${API_URL}/${id}`, { method: 'DELETE' });
      if (!response.ok) throw new Error(`Server returned ${response.status}`);
      setMessage('Student deleted successfully.');
      loadStudents();
    } catch (err) {
      setError('Delete failed. (' + err.message + ')');
    }
  };

  const filtered = students.filter((student) =>
    String(student.name || '').toLowerCase().includes(searchText.toLowerCase()) ||
    String(student.department || '').toLowerCase().includes(searchText.toLowerCase())
  );

  return (
    <>
      <section className="page-head">
        <h1>Backend Students (CRUD)</h1>
        <p>Data comes from <code>{API_URL}</code> using fetch. Start the backend first.</p>
      </section>

      <section className="card demo-card wide">
        <h3>{editingId ? 'Update Student' : 'Add Student'}</h3>
        <form onSubmit={handleSubmit}>
          <div className="form-grid">
            <label>Name
              <input name="name" value={form.name} onChange={handleChange} required placeholder="Student name" />
            </label>
            <label>Department
              <select name="department" value={form.department} onChange={handleChange}>
                {['CSE', 'ECE', 'IT', 'MECH', 'EEE'].map((d) => (
                  <option key={d} value={d}>{d}</option>
                ))}
              </select>
            </label>
            <label>Marks
              <input name="marks" type="number" min="0" max="100" value={form.marks} onChange={handleChange} required placeholder="0-100" />
            </label>
          </div>
          <div className="button-row">
            <button type="submit">{editingId ? 'Update' : 'Add Student'}</button>
            {editingId && (
              <button type="button" className="secondary" onClick={() => { setEditingId(null); setForm(emptyForm); }}>
                Cancel Edit
              </button>
            )}
            <button type="button" className="secondary" onClick={loadStudents}>Reload</button>
          </div>
        </form>
        {message && <p className="success">{message}</p>}
      </section>

      <div className="search-box">
        <label htmlFor="backend-search">Search backend students</label>
        <input
          id="backend-search" type="text" placeholder="Search by name or department"
          value={searchText} onChange={(event) => setSearchText(event.target.value)}
        />
      </div>

      {loading && <p className="status">Loading students from backend…</p>}
      {error && <p className="error-box">{error}</p>}
      {!loading && !error && filtered.length === 0 && (
        <p className="empty-state">No students returned by the backend.</p>
      )}

      <div className="card-grid">
        {filtered.map((student) => (
          <article className="student-card" key={student.id}>
            <div className="avatar" aria-hidden="true">{String(student.name || '?').charAt(0)}</div>
            <div className="student-card-body">
              <h3>{student.name}</h3>
              <p>ID: {student.id} · Department: {student.department}</p>
              <p>Marks: <strong>{student.marks}/100</strong></p>
              <div className="button-row">
                <button type="button" className="secondary" onClick={() => startEdit(student)}>Edit</button>
                <button type="button" className="danger" onClick={() => deleteStudent(student.id)}>Delete</button>
              </div>
            </div>
          </article>
        ))}
      </div>
    </>
  );
}

export default BackendStudentsPage;
