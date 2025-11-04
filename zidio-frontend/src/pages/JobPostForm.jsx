import React, { useState } from 'react';
import http from '../api/http';
import { useNavigate } from 'react-router-dom';

export default function JobPostForm(){
  const [job, setJob] = useState({ title: '', description: '', jobType: 'FULL_TIME', skills: '', salary: '' });
  const navigate = useNavigate();

  const submit = async (e) =>{
    e.preventDefault();
    await http.post('/jobposts', job).catch(()=>{});
    navigate('/recruiter/my-jobs');
  };

  return (
    <div className="p-6 max-w-xl mx-auto">
      <h2 className="text-xl mb-4">Post a Job</h2>
      <form onSubmit={submit} className="space-y-2">
        <input className="w-full border p-2" placeholder="Title" value={job.title} onChange={e=>setJob({...job, title: e.target.value})} />
        <textarea className="w-full border p-2" placeholder="Description" value={job.description} onChange={e=>setJob({...job, description: e.target.value})} />
        <select className="w-full border p-2" value={job.jobType} onChange={e=>setJob({...job, jobType: e.target.value})}>
          <option>FULL_TIME</option>
          <option>PART_TIME</option>
          <option>INTERN</option>
          <option>REMOTE</option>
        </select>
        <input className="w-full border p-2" placeholder="Skills" value={job.skills} onChange={e=>setJob({...job, skills: e.target.value})} />
        <input className="w-full border p-2" placeholder="Salary" value={job.salary} onChange={e=>setJob({...job, salary: e.target.value})} />
        <button className="w-full bg-green-600 text-white p-2 rounded">Post Job</button>
      </form>
    </div>
  );
}
