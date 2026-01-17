'use client';

import { createContext, useContext, useState, useEffect, ReactNode } from 'react';

interface User {
  username?: string;
  email?: string;
  roles?: any[];
}

interface AuthContextType {
  user: User | null;
  loading: boolean;
  refetchUser: () => Promise<void>;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<User | null>(null);
  const [loading, setLoading] = useState(true);

  const fetchUser = async () => {
    try {
      const res = await fetch('/api/me', {
        credentials: 'include'
      });
      
      // Check if response has content
      const contentLength = res.headers.get('content-length');
      const contentType = res.headers.get('content-type');
      
      if (!res.ok || !contentLength || contentLength === '0') {
        setUser(null);
      } else if (contentType && contentType.includes('application/json')) {
        const data = await res.json();
        if (data && data.username) {
          setUser(data);
        } else {
          setUser(null);
        }
      } else {
        setUser(null);
      }
    } catch (error) {
      console.error('Error fetching user:', error);
      setUser(null);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchUser();
  }, []);

  return (
    <AuthContext.Provider value={{ user, loading, refetchUser: fetchUser }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (context === undefined) {
    throw new Error('useAuth must be used within an AuthProvider');
  }
  return context;
}
