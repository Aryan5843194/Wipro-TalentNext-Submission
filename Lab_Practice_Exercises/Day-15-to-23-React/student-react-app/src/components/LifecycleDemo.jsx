import { Component, useEffect, useState } from 'react';

// Day 18 - Class component lifecycle methods.
// componentDidMount   -> runs after the component is added to the page
// componentDidUpdate  -> runs after state/props change
// componentWillUnmount-> runs before the component is removed
export class LifecycleClassDemo extends Component {
  constructor(props) {
    super(props);
    this.state = { count: 0, log: 'Constructor: state is created.' };
  }

  componentDidMount() {
    this.setState({ log: 'componentDidMount: component is now on the page.' });
  }

  componentDidUpdate(prevProps, prevState) {
    if (prevState.count !== this.state.count) {
      console.log(`componentDidUpdate: count changed to ${this.state.count}`);
    }
  }

  componentWillUnmount() {
    console.log('componentWillUnmount: component is being removed.');
  }

  render() {
    return (
      <section className="card demo-card">
        <h3>Class Lifecycle Example</h3>
        <p>{this.state.log}</p>
        <p>Count: <strong>{this.state.count}</strong></p>
        <button
          type="button"
          onClick={() => this.setState({ count: this.state.count + 1 })}
        >
          Update State
        </button>
        <p className="note">Open the browser console to see update/unmount logs.</p>
      </section>
    );
  }
}

// The same idea with hooks: useEffect replaces the lifecycle methods.
// - useEffect(fn, [])      -> like componentDidMount
// - useEffect(fn, [count]) -> like componentDidUpdate for count
// - return cleanup function -> like componentWillUnmount
export function LifecycleHooksDemo() {
  const [count, setCount] = useState(0);
  const [log, setLog] = useState('Component created.');

  useEffect(() => {
    setLog('useEffect with [] ran once after mount.');
    return () => console.log('Cleanup: like componentWillUnmount.');
  }, []);

  useEffect(() => {
    if (count > 0) console.log(`useEffect [count]: count is now ${count}`);
  }, [count]);

  return (
    <section className="card demo-card">
      <h3>useEffect Equivalent</h3>
      <p>{log}</p>
      <p>Count: <strong>{count}</strong></p>
      <button type="button" onClick={() => setCount(count + 1)}>Update State</button>
    </section>
  );
}
