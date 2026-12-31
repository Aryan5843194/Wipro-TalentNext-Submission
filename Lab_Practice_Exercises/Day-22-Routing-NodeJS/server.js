// Day 22 - Simple Node.js HTTP server (no framework).
// Run:  node server.js
// Then open:
//   http://localhost:3000/            -> welcome message (JSON)
//   http://localhost:3000/students    -> all students (JSON)
//   http://localhost:3000/students/1  -> one student by id (JSON)
//
// Concepts used here:
// - http module: creates the server
// - Buffer: request body data arrives in chunks (Buffers)
// - Streams: req is a readable stream, res is a writable stream
// - fs module: can read/write files (shown in the /about-file route note)

const http = require('http');
const fs = require('fs');
const path = require('path');

const students = [
  { id: 1, name: 'Aryan Singh', department: 'CSE', marks: 88, roll: '2300030048' },
  { id: 2, name: 'Priya Sharma', department: 'CSE', marks: 92, roll: '2300030051' },
  { id: 3, name: 'Rahul Verma', department: 'ECE', marks: 76, roll: '2300030062' },
  { id: 4, name: 'Sneha Reddy', department: 'IT', marks: 95, roll: '2300030074' },
  { id: 5, name: 'Kiran Kumar', department: 'MECH', marks: 64, roll: '2300030089' },
];

function sendJson(res, statusCode, data) {
  const body = JSON.stringify(data, null, 2);
  res.writeHead(statusCode, {
    'Content-Type': 'application/json',
    'Access-Control-Allow-Origin': '*', // allow the React app to call this API
  });
  res.end(body);
}

const server = http.createServer((req, res) => {
  // Read the request body using streams + Buffer chunks.
  const chunks = [];
  req.on('data', (chunk) => chunks.push(chunk)); // chunk is a Buffer
  req.on('end', () => {
    const bodyText = Buffer.concat(chunks).toString();
    if (bodyText) console.log('Request body:', bodyText);

    const url = req.url;

    if (url === '/') {
      sendJson(res, 200, {
        message: 'Welcome to the Student Node.js Server',
        student: 'Aryan Singh',
        roll: '2300030048',
        routes: ['/students', '/students/:id', '/health'],
      });
    } else if (url === '/health') {
      sendJson(res, 200, { status: 'UP' });
    } else if (url === '/students') {
      sendJson(res, 200, students);
    } else if (url.startsWith('/students/')) {
      const id = Number(url.split('/')[2]);
      const student = students.find((item) => item.id === id);
      if (student) {
        sendJson(res, 200, student);
      } else {
        sendJson(res, 404, { error: 'Student not found' });
      }
    } else if (url === '/readme') {
      // fs example: read this folder's README file and send it as text.
      const filePath = path.join(__dirname, 'README.md');
      fs.readFile(filePath, 'utf8', (error, data) => {
        if (error) {
          sendJson(res, 500, { error: 'Could not read README.md' });
          return;
        }
        res.writeHead(200, { 'Content-Type': 'text/plain' });
        res.end(data);
      });
    } else {
      sendJson(res, 404, { error: 'Route not found' });
    }
  });
});

const PORT = 3000;
server.listen(PORT, () => {
  console.log(`Server is running at http://localhost:${PORT}`);
  console.log(`Students API: http://localhost:${PORT}/students`);
});
