import { Link, useNavigate } from 'react-router-dom';
import { useEffect, useState } from 'react';
import { jwtDecode } from 'jwt-decode';
import { FaUserCircle, FaSignOutAlt, FaHome, FaSignInAlt, FaUserPlus } from 'react-icons/fa';

const Navbar = () => {
  const navigate = useNavigate();
  const token = localStorage.getItem('token');
  const isLoggedIn = !!token;

  let username = '';
  if (token) {
    try {
      const decoded = jwtDecode(token);
      username = decoded.sub || decoded.username || 'User';
    } catch (error) {
      console.error('Invalid token:', error);
    }
  }

  const logout = () => {
    localStorage.removeItem('token');
    navigate('/login');
    window.location.reload();
  };

  return (
    <nav className="bg-gray-900 text-white p-4 flex justify-between items-center shadow-lg animate-fadeIn">
      <div className="flex items-center space-x-6">
        <Link to="/" className="flex items-center space-x-2 hover:text-blue-400 transition duration-300">
          <FaHome size={22} />
          <span className="font-semibold text-lg">Home</span>
        </Link>

        {!isLoggedIn && (
          <>
            <Link to="/login" className="flex items-center space-x-2 hover:text-green-400 transition duration-300">
              <FaSignInAlt size={20} />
              <span>Login</span>
            </Link>
            <Link to="/register" className="flex items-center space-x-2 hover:text-yellow-400 transition duration-300">
              <FaUserPlus size={20} />
              <span>Register</span>
            </Link>
          </>
        )}
      </div>

      {isLoggedIn && (
        <div className="flex items-center space-x-4">
          <div className="flex items-center space-x-2 text-blue-300 font-medium">
            <FaUserCircle size={28} />
            <span>{username}</span>
          </div>
          <button
            onClick={logout}
            className="flex items-center space-x-2 bg-red-600 hover:bg-red-700 px-4 py-2 rounded transition duration-300"
            title="Logout"
          >
            <FaSignOutAlt size={20} />
            <span>Logout</span>
          </button>
        </div>
      )}
    </nav>
  );
};

export default Navbar;
