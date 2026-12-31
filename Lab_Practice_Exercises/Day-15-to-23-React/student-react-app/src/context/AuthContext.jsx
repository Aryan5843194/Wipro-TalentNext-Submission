import { createContext, useContext, useState } from 'react';

// Day 21 - AuthContext using the Context API.
// Any component inside AuthProvider can read the logged-in user
// with useAuth(), without passing props through every level.
const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);

  const login = (name) => setUser({ name: name || 'Aryan Singh', roll: '2300030048' });
  const logout = () => setUser(null);

  return (
    <AuthContext.Provider value={{ user, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) throw new Error('useAuth must be used inside AuthProvider');
  return context;
}

export default AuthContext;
