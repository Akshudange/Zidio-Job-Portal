import React, { createContext, useState, useEffect } from 'react';
import http from '../api/http';


export const AuthContext = createContext();


export function AuthProvider({ children }) {
const [user, setUser] = useState(null);
const [loading, setLoading] = useState(true);


useEffect(() => {
const token = localStorage.getItem('token');
if (token) {
// try to fetch user profile
http.get('/auth/me')
.then(res => setUser(res.data))
.catch(() => { localStorage.removeItem('token'); setUser(null); })
.finally(() => setLoading(false));
} else setLoading(false);
}, []);


const login = async (credentials) => {
const res = await http.post('/auth/login', credentials);
localStorage.setItem('token', res.data.token);
setUser(res.data.user);
return res.data;
};


const logout = async () => {
// optional: call backend logout to blacklist token
localStorage.removeItem('token');
setUser(null);
};


const register = async (payload) => {
const res = await http.post('/auth/register', payload);
return res.data;
};


return (
<AuthContext.Provider value={{ user, loading, login, logout, register }}>
{children}
</AuthContext.Provider>
);
}