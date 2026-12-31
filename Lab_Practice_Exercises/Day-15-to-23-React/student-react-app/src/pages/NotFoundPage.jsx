import { Link } from 'react-router-dom';

// Shown for any unknown route (path="*").
function NotFoundPage() {
  return (
    <section className="card about-card">
      <p className="eyebrow">404</p>
      <h1>Page Not Found</h1>
      <p>The page you are looking for does not exist.</p>
      <Link className="button-link" to="/">Go to Home</Link>
    </section>
  );
}

export default NotFoundPage;
