import type { NextConfig } from "next";

const nextConfig = {
  // Disable Next.js built-in authentication
  // All auth is handled by Gateway
  
  async rewrites() {
    return [
      {
        source: '/api/:path*',
        destination: 'http://localhost:8080/api/:path*', // Proxy to Gateway
      },
      {
        source: '/oauth2/:path*',
        destination: 'http://localhost:8080/oauth2/:path*', // Proxy OAuth2 endpoints
      },
      {
        source: '/logout',
        destination: 'http://localhost:8080/logout', // Proxy logout endpoint
      },
    ];
  },
  
  // Important: This tells Next.js it's behind a proxy
  async headers() {
    return [
      {
        source: '/:path*',
        headers: [
          {
            key: 'X-Forwarded-Host',
            value: 'localhost:8080',
          },
        ],
      },
    ];
  },
};


export default nextConfig;
