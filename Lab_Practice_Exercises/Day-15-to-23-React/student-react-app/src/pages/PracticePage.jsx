import Counter from '../components/Counter.jsx';
import MarksCalculator from '../components/MarksCalculator.jsx';
import EventsDemo from '../components/EventsDemo.jsx';
import RefDemo from '../components/RefDemo.jsx';
import { LifecycleClassDemo, LifecycleHooksDemo } from '../components/LifecycleDemo.jsx';
import {
  ControlledRegistrationForm,
  UncontrolledRegistrationForm,
} from '../components/RegistrationForm.jsx';
import StudentList from '../components/StudentList.jsx';
import CourseList from '../components/CourseList.jsx';
import RenderPropsDemo from '../components/RenderPropsDemo.jsx';
import withLogger from '../hoc/withLogger.jsx';
import { useAppContext } from '../context/AppContext.jsx';

// Day 20 - The same withLogger HOC wraps two different components.
const LoggedStudentList = withLogger(StudentList, 'StudentList');
const LoggedCourseList = withLogger(CourseList, 'CourseList');

// Practice page collects the Day 17-20 exercises in one place.
function PracticePage() {
  const { students, courses } = useAppContext();

  return (
    <>
      <section className="page-head">
        <h1>React Practice Exercises</h1>
        <p>State, events, refs, lifecycle, forms, HOC and render props.</p>
      </section>

      <h2 className="day-title">Day 17 — Props and State</h2>
      <div className="demo-grid">
        <Counter />
        <MarksCalculator />
      </div>

      <h2 className="day-title">Day 18 — Events, Refs and Lifecycle</h2>
      <div className="demo-grid">
        <EventsDemo />
        <RefDemo />
        <LifecycleClassDemo />
        <LifecycleHooksDemo />
      </div>

      <h2 className="day-title">Day 19 — Forms</h2>
      <div className="demo-grid">
        <ControlledRegistrationForm />
        <UncontrolledRegistrationForm />
      </div>

      <h2 className="day-title">Day 20 — HOC and Render Props</h2>
      <h3>StudentList wrapped with withLogger</h3>
      <LoggedStudentList students={students} />
      <h3>CourseList wrapped with withLogger</h3>
      <LoggedCourseList courses={courses} />
      <RenderPropsDemo students={students} />
    </>
  );
}

export default PracticePage;
