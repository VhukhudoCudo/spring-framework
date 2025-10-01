import { useEffect, useState } from 'react';
import { jwtDecode } from 'jwt-decode';  // <-- named import here

const Home = () => {
  const [username, setUsername] = useState('');
  const [message, setMessage] = useState('');

  useEffect(() => {
    const token = localStorage.getItem('token');

    if (token) {
      try {
        const decoded = jwtDecode(token);
        setUsername(decoded.sub || decoded.username || 'User');
      } catch (err) {
        console.error('Invalid token', err);
      }
    }

    fetch('http://localhost:8080/api/protected-endpoint', {
      headers: { Authorization: `Bearer ${token}` },
    })
      .then(res => res.json())
      .then(data => setMessage(data.message))
      .catch(err => console.log(err));
  }, []);

  return (
    <div className="container fade-in">
      <h1 className="pulse">😊 Welcome, {username}!</h1>
      <p>This is your protected home page.</p>
      <p>Message from backend: {message}</p>
    </div>
  );
};

export default Home;
