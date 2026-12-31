import { useState } from 'react';
import StudentList from './StudentList.jsx';

// Day 17 - Search with state. Typing updates the search text,
// and the filtered list is shown immediately.
function StudentSearch({ students }) {
  const [searchText, setSearchText] = useState('');

  const filteredStudents = students.filter((student) =>
    student.name.toLowerCase().includes(searchText.toLowerCase()) ||
    student.department.toLowerCase().includes(searchText.toLowerCase())
  );

  return (
    <section>
      <div className="search-box">
        <label htmlFor="student-search">Search by name or department</label>
        <input
          id="student-search"
          type="text"
          placeholder="Example: Priya or CSE"
          value={searchText}
          onChange={(event) => setSearchText(event.target.value)}
        />
        <p>{filteredStudents.length} student(s) found</p>
      </div>
      <StudentList students={filteredStudents} />
    </section>
  );
}

export default StudentSearch;
