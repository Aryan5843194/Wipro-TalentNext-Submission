import CourseList from '../components/CourseList.jsx';
import { useAppContext } from '../context/AppContext.jsx';

// Day 21 - Courses page (route: /courses)
function CoursesPage() {
  const { courses } = useAppContext();

  return (
    <>
      <section className="page-head">
        <h1>Courses</h1>
        <p>Courses I am learning during full stack practice.</p>
      </section>
      <CourseList courses={courses} />
    </>
  );
}

export default CoursesPage;
