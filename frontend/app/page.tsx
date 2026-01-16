'use client';

import Image from "next/image";
import Link from "next/link";

export default function Home() {
  const handleLogin = () => {
    window.location.href = 'http://localhost:8080/oauth2/authorization/gateway-client';
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 via-purple-50 to-pink-50">
      {/* Header */}
      <header className="bg-white/80 backdrop-blur-sm shadow-md">
        <div className="container mx-auto px-4 py-4">
          <div className="flex justify-between items-center">
            <div className="flex items-center space-x-3">
              <div className="text-3xl">🏪</div>
              <h1 className="text-2xl font-bold text-gray-800">Store</h1>
            </div>
            <nav className="flex items-center space-x-4">
              <Link 
                href="/products"
                className="text-gray-600 hover:text-gray-900 font-medium transition duration-200"
              >
                Products
              </Link>
              <button
                onClick={handleLogin}
                className="bg-gradient-to-r from-blue-500 to-indigo-600 hover:from-blue-600 hover:to-indigo-700 text-white font-semibold py-2 px-6 rounded-lg transition duration-200 shadow-md hover:shadow-lg"
              >
                Login
              </button>
            </nav>
          </div>
        </div>
      </header>

      {/* Hero Section */}
      <main className="container mx-auto px-4 py-16">
        <div className="text-center max-w-4xl mx-auto">
          <div className="mb-8">
            <div className="inline-block">
              <Image
                className="dark:invert"
                src="/next.svg"
                alt="Next.js logo"
                width={180}
                height={37}
                priority
              />
            </div>
          </div>
          
          <h1 className="text-5xl md:text-6xl font-bold text-gray-900 mb-6 leading-tight">
            Welcome to Our Store
          </h1>
          
          <p className="text-xl text-gray-600 mb-8 max-w-2xl mx-auto">
            Discover amazing products secured with OAuth2 authentication via Spring Boot Gateway
          </p>

          <div className="flex flex-col sm:flex-row gap-4 justify-center items-center mb-12">
            <button
              onClick={handleLogin}
              className="flex h-14 w-full sm:w-auto items-center justify-center gap-3 rounded-xl bg-gradient-to-r from-blue-500 to-indigo-600 hover:from-blue-600 hover:to-indigo-700 px-8 text-white font-semibold text-lg transition-all duration-200 shadow-lg hover:shadow-xl transform hover:scale-105"
            >
              <span className="text-2xl">🔐</span>
              Login with OAuth2
            </button>
            <Link
              href="/products"
              className="flex h-14 w-full sm:w-auto items-center justify-center gap-3 rounded-xl border-2 border-indigo-500 px-8 text-indigo-600 font-semibold text-lg transition-all duration-200 hover:bg-indigo-50"
            >
              <span className="text-2xl">🛍️</span>
              View Products
            </Link>
          </div>

          {/* Features */}
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mt-16">
            <div className="bg-white rounded-2xl shadow-lg p-8 hover:shadow-xl transition duration-300">
              <div className="text-5xl mb-4">🔒</div>
              <h3 className="text-xl font-bold text-gray-800 mb-2">Secure Authentication</h3>
              <p className="text-gray-600">OAuth2 authentication via Spring Boot Gateway</p>
            </div>
            
            <div className="bg-white rounded-2xl shadow-lg p-8 hover:shadow-xl transition duration-300">
              <div className="text-5xl mb-4">⚡</div>
              <h3 className="text-xl font-bold text-gray-800 mb-2">Fast & Modern</h3>
              <p className="text-gray-600">Built with Next.js and Spring Boot</p>
            </div>
            
            <div className="bg-white rounded-2xl shadow-lg p-8 hover:shadow-xl transition duration-300">
              <div className="text-5xl mb-4">🎨</div>
              <h3 className="text-xl font-bold text-gray-800 mb-2">Beautiful UI</h3>
              <p className="text-gray-600">Responsive design with Tailwind CSS</p>
            </div>
          </div>

          {/* Tech Stack */}
          <div className="mt-16 bg-white rounded-2xl shadow-lg p-8">
            <h2 className="text-2xl font-bold text-gray-800 mb-6">Tech Stack</h2>
            <div className="flex flex-wrap justify-center gap-4">
              <span className="bg-gray-100 px-6 py-3 rounded-full text-gray-700 font-medium">Next.js</span>
              <span className="bg-gray-100 px-6 py-3 rounded-full text-gray-700 font-medium">Spring Boot</span>
              <span className="bg-gray-100 px-6 py-3 rounded-full text-gray-700 font-medium">OAuth2</span>
              <span className="bg-gray-100 px-6 py-3 rounded-full text-gray-700 font-medium">Tailwind CSS</span>
              <span className="bg-gray-100 px-6 py-3 rounded-full text-gray-700 font-medium">TypeScript</span>
            </div>
          </div>
        </div>
      </main>

      {/* Footer */}
      <footer className="bg-white mt-16 py-8 shadow-inner">
        <div className="container mx-auto px-4 text-center text-gray-600">
          <p className="mb-2">© 2026 Store. Secured with OAuth2 via Spring Boot Gateway.</p>
          <div className="flex justify-center gap-6 text-sm">
            <a href="https://nextjs.org/docs" target="_blank" rel="noopener noreferrer" className="hover:text-gray-900">
              Next.js Docs
            </a>
            <a href="https://spring.io/projects/spring-boot" target="_blank" rel="noopener noreferrer" className="hover:text-gray-900">
              Spring Boot
            </a>
          </div>
        </div>
      </footer>
    </div>
  );
}
