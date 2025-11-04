import React, { useState, useContext } from 'react';
import { useNavigate } from 'react-router-dom';
import { AuthContext } from '../context/AuthContext';

export default function RegisterPage() {
  const { register } = useContext(AuthContext);
  const navigate = useNavigate();
  const [form, setForm] = useState({ name: '', email: '', password: '', role: 'JOBSEEKER' });
  const [error, setError] = useState(null);

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await register(form);
      navigate('/admin/logs');
    } catch (err) {
      setError(err.response?.data?.message || 'Register failed');
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center">
      <form onSubmit={handleSubmit} className="w-96 bg-white p-6 rounded shadow">
        <h2 className="text-xl font-semibold mb-4">Register</h2>
        {error && <div className="text-red-600 mb-2">{error}</div>}
        <input className="w-full border p-2 mb-2 rounded" placeholder="Name" value={form.name} onChange={e => setForm({...form, name: e.target.value})} required />
        <input className="w-full border p-2 mb-2 rounded" placeholder="Email" type="email" value={form.email} onChange={e => setForm({...form, email: e.target.value})} required />
        <input className="w-full border p-2 mb-2 rounded" placeholder="Password" type="password" value={form.password} onChange={e => setForm({...form, password: e.target.value})} required />
        <select className="w-full border p-2 mb-4 rounded" value={form.role} onChange={e => setForm({...form, role: e.target.value})}>
          <option value="JOBSEEKER">Jobseeker</option>
          <option value="RECRUITER">Recruiter</option>
          <option value="ADMIN">Admin</option>
        </select>
        <button className="w-full bg-blue-600 text-white p-2 rounded">Register</button>
        <div className="mt-3 text-center text-sm text-gray-600">Already have an account? <a href="/login" className="text-blue-600">Login</a></div>
      </form>
    </div>
  );
}
