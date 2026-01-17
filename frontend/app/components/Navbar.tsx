'use client';

import Link from "next/link";
import { useAuth } from "../context/AuthContext";

export default function Navbar() {
  const { user, loading } = useAuth();

  const handleLogin = () => {
    window.location.href = '/oauth2/authorization/gateway-client';
  };

  const handleLogout = () => {
    window.location.href = 'http://localhost:8080/logout';
  };

  return (
    <header className="bg-white/80 backdrop-blur-sm shadow-md">
      <div className="container mx-auto px-4 py-4">
        <div className="flex justify-between items-center">
          <Link href="/" className="flex items-center space-x-3 hover:opacity-80 transition">
            <div className="text-3xl">🏪</div>
            <h1 className="text-2xl font-bold text-gray-800">Store</h1>
          </Link>
          <nav className="flex items-center space-x-4">
            <Link 
              href="/products"
              className="text-gray-600 hover:text-gray-900 font-medium transition duration-200"
            >
              Products
            </Link>
            {loading ? (
              <button
                disabled
                className="bg-gray-300 text-gray-600 font-semibold py-2 px-6 rounded-lg cursor-not-allowed"
              >
                Loading...
              </button>
            ) : user ? (
              <div className="flex items-center space-x-3">
                <div className="flex items-center bg-gradient-to-r from-blue-500 to-indigo-600 text-white rounded-full px-4 py-2 shadow-md">
                  <div className="flex items-center justify-center w-8 h-8 bg-white text-indigo-600 rounded-full font-bold text-sm mr-2">
                    {(user.username || user.email || 'U').charAt(0).toUpperCase()}
                  </div>
                  <span className="font-medium">{user.username || user.email || 'User'}</span>
                </div>
                <button
                  onClick={handleLogout}
                  className="bg-gradient-to-r from-red-500 to-red-600 hover:from-red-600 hover:to-red-700 text-white font-semibold py-2 px-6 rounded-lg transition duration-200 shadow-md hover:shadow-lg"
                >
                  Logout
                </button>
              </div>
            ) : (
              <button
                onClick={handleLogin}
                className="bg-gradient-to-r from-blue-500 to-indigo-600 hover:from-blue-600 hover:to-indigo-700 text-white font-semibold py-2 px-6 rounded-lg transition duration-200 shadow-md hover:shadow-lg"
              >
                Login
              </button>
            )}
          </nav>
        </div>
      </div>
    </header>
  );
}