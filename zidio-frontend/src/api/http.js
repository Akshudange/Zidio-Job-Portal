import axios from 'axios';


const http = axios.create({
baseURL: process.env.REACT_APP_API_URL || 'http://localhost:8080/api/auth/register',
headers: { 'Content-Type': 'application/json' },
});


// attach token if present
http.interceptors.request.use((config) => {
const token = localStorage.getItem('token');
if (token) config.headers.Authorization = `Bearer ${token}`;
return config;
});


export default http;