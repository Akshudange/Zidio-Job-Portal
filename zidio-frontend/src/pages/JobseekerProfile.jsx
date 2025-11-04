import React, { useState, useEffect } from 'react';
import http from '../api/http';
import { useNavigate } from 'react-router-dom';

export default function JobseekerProfile(){
  const [profile, setProfile] = useState({ userName: '', userEmail: '', collegeName: '', universityName: '', courseName: '', passoutYear: '', skills: '' });
  const navigate = useNavigate();

  useEffect(()=>{
    http.get('/jobseeker/profile').then(r=>setProfile(r.data)).catch(()=>{});
  },[]);

  const submit = async (e) =>{
    e.preventDefault();
    await http.post('/jobseeker/profile', profile).catch(()=>{});
    navigate('/jobseeker/dashboard');
  };

  return (
    <div className="p-6 max-w-xl mx-auto">
      <h2 className="text-xl font-semibold mb-4">Complete Jobseeker Profile</h2>
      <form onSubmit={submit} className="space-y-2">
        <input className="w-full border p-2" value={profile.userName} onChange={e=>setProfile({...profile, userName: e.target.value})} placeholder="Full name" />
        <input className="w-full border p-2" value={profile.userEmail} onChange={e=>setProfile({...profile, userEmail: e.target.value})} placeholder="Email" />
        <input className="w-full border p-2" value={profile.collegeName} onChange={e=>setProfile({...profile, collegeName: e.target.value})} placeholder="College" />
        <input className="w-full border p-2" value={profile.universityName} onChange={e=>setProfile({...profile, universityName: e.target.value})} placeholder="University" />
        <input className="w-full border p-2" value={profile.courseName} onChange={e=>setProfile({...profile, courseName: e.target.value})} placeholder="Course" />
        <input className="w-full border p-2" value={profile.passoutYear} onChange={e=>setProfile({...profile, passoutYear: e.target.value})} placeholder="Passout Year" />
        <input className="w-full border p-2" value={profile.skills} onChange={e=>setProfile({...profile, skills: e.target.value})} placeholder="Skills (comma separated)" />
        <button className="w-full bg-blue-600 text-white p-2 rounded">Save & Continue</button>
      </form>
    </div>
  );
}
