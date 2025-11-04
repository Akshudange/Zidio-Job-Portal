import React, { useState } from 'react';
import http from '../api/http';
import { useSearchParams, useNavigate } from 'react-router-dom';

export default function ApplicationPage(){
  const [params] = useSearchParams();
  const jobId = params.get('jobId');
  const [form, setForm] = useState({ jobseekerId: '', resumeUrl: '', coverLetter: '' });
  const navigate = useNavigate();

  const submit = async (e) =>{
    e.preventDefault();
    await http.post('/applications', { ...form, jobId }).catch(()=>{});
    alert('Application submitted');
    navigate('/jobseeker/dashboard');
  };

  return (
    <div className="p-6 max-w-xl mx-auto">
      <h2 className="text-xl mb-4">Apply for Job</h2>
      <form onSubmit={submit} className="space-y-2">
        <input className="w-full border p-2" placeholder="Your userId (if needed)" value={form.jobseekerId} onChange={e=>setForm({...form, jobseekerId: e.target.value})} />
        <input className="w-full border p-2" placeholder="Resume URL" value={form.resumeUrl} onChange={e=>setForm({...form, resumeUrl: e.target.value})} />
        <textarea className="w-full border p-2" placeholder="Cover letter" value={form.coverLetter} onChange={e=>setForm({...form, coverLetter: e.target.value})} />
        <button className="w-full bg-blue-600 text-white p-2 rounded">Submit Application</button>
      </form>
    </div>
  );
}
