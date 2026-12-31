import { createContext, useContext, useState } from 'react';
import { students as sampleStudents, courses as sampleCourses } from '../data/students.js';

// Day 21 - General Context API example: shared app data (students,
// courses and a theme value) available to all pages.
const AppContext = createContext(null);

export function AppProvider({ children }) {
  const [students] = useState(sampleStudents);
  const [courses] = useState(sampleCourses);
  const [theme, setTheme] = useState('light');

  const toggleTheme = () => setTheme(theme === 'light' ? 'dark' : 'light');

  return (
    <AppContext.Provider value={{ students, courses, theme, toggleTheme }}>
      <div className={theme === 'dark' ? 'theme-dark' : 'theme-light'}>{children}</div>
    </AppContext.Provider>
  );
}

export function useAppContext() {
  const context = useContext(AppContext);
  if (!context) throw new Error('useAppContext must be used inside AppProvider');
  return context;
}

export default AppContext;
