'use client';

import { useState, useEffect } from 'react';

export default function LoginButton() {
  const [user, setUser] = useState<any>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    // Check if user is authenticated
    fetch('/api/me', {
      credentials: 'include'
    })
      .then(res => {
        if (res.ok) {
          return res.json();
        }
        throw new Error('Not authenticated');
      })
      .then(data => {
        setUser(data);
        setLoading(false);
      })
      .catch(() => {
        setUser(null);
        setLoading(false);
      });
  }, []);

  const handleLogin = () => {
    // Redirect to Gateway's OAuth2 login endpoint
    window.location.href = '/oauth2/authorization/gateway-client';
  };

  const handleLogout = () => {
    // Redirect to Gateway's logout endpoint
    window.location.href = 'http://localhost:8080/logout';
  };

  if (loading) {
    return (
      <button
        disabled
        className="bg-gray-300 text-gray-600 font-semibold py-2 px-6 rounded-lg cursor-not-allowed"
      >
        Loading...
      </button>
    );
  }

  if (user) {
    return (
      <div className="flex items-center space-x-4">
        <span className="text-gray-700 font-medium">Welcome, {user.username || user.email || 'User'}</span>
        <button
          onClick={handleLogout}
          className="bg-gradient-to-r from-red-500 to-red-600 hover:from-red-600 hover:to-red-700 text-white font-semibold py-2 px-6 rounded-lg transition duration-200 shadow-md hover:shadow-lg"
        >
          Logout
        </button>
      </div>
    );
  }

  return (
    <button
      onClick={handleLogin}
      className="bg-gradient-to-r from-blue-500 to-indigo-600 hover:from-blue-600 hover:to-indigo-700 text-white font-semibold py-2 px-6 rounded-lg transition duration-200 shadow-md hover:shadow-lg"
    >
      Login
    </button>
  );
}