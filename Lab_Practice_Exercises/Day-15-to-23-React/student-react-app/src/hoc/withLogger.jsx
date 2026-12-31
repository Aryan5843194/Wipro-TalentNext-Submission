import { useEffect } from 'react';

// Day 20 - Higher Order Component (HOC).
// withLogger takes a component and returns a new component that
// logs when it mounts and shows a small "logged" label above it.
// The same HOC is used for StudentList and CourseList.
function withLogger(WrappedComponent, componentName) {
  function WithLogger(props) {
    useEffect(() => {
      console.log(`[withLogger] ${componentName} mounted with props:`, props);
    }, []); // eslint-disable-line react-hooks/exhaustive-deps

    return (
      <div className="hoc-wrapper">
        <p className="hoc-label">withLogger → {componentName} (check browser console)</p>
        <WrappedComponent {...props} />
      </div>
    );
  }

  WithLogger.displayName = `withLogger(${componentName})`;
  return WithLogger;
}

export default withLogger;
