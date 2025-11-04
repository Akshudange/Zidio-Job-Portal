import React, { useEffect, useState } from 'react';
import http from '../api/http';
import { useNavigate } from 'react-router-dom';

export default function AdminActionLogPage(){
  const [form, setForm] = useState({ adminId: '', targetUserId: '', action: '' });
  const [logs, setLogs] = useState([]);
  const navigate = useNavigate();

  useEffect(()=>{
    http.get('/admin/logs').then(r=>setLogs(r.data)).catch(()=>{});
  },[]);

  const submit = async (e)=>{
    e.preventDefault();
    await http.post('/admin/logs', form).catch(()=>{});
    navigate('/jobseeker/profile');
  };

  return (
    <div className="p-6 max-w-3xl mx-auto">
      <h2 className="text-xl font-semibold mb-4">Admin Action Log</h2>
      <form onSubmit={submit} className="mb-6">
        <input className="w-full border p-2 mb-2" placeholder="Admin ID" value={form.adminId} onChange={e=>setForm({...form, adminId: e.target.value})} />
        <input className="w-full border p-2 mb-2" placeholder="Target User ID" value={form.targetUserId} onChange={e=>setForm({...form, targetUserId: e.target.value})} />
        <input className="w-full border p-2 mb-2" placeholder="Action" value={form.action} onChange={e=>setForm({...form, action: e.target.value})} />
        <button className="bg-blue-600 text-white p-2 rounded">Save Log & Continue</button>
      </form>

      <h3 className="text-lg font-medium mb-2">Recent Logs</h3>
      <div className="space-y-2">
        {logs.map(l=> (
          <div key={l.id} className="border p-2 rounded">{l.adminId} → {l.action} @ {new Date(l.timeStamp).toLocaleString()}</div>
        ))}
      </div>
    </div>
  );
}
