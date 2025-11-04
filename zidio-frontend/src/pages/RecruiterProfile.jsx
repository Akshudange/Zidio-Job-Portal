import React, { useState, useEffect } from 'react';
import http from '../api/http';
import { useNavigate } from 'react-router-dom';

export default function RecruiterProfile(){
  const [profile, setProfile] = useState({ recruitername: '', companyName: '', recruiterCompanyEmail: '', recruiterPhone: '', companyWebsite: '', companyLocation: '' });
  const navigate = useNavigate();

  useEffect(()=>{ http.get('/recruiter/profile').then(r=>setProfile(r.data)).catch(()=>{}); },[]);

  const submit = async (e)=>{ e.preventDefault(); await http.post('/recruiter/profile', profile).catch(()=>{}); navigate('/recruiter/dashboard'); };

  return (
    <div className="p-6 max-w-xl mx-auto">
      <h2 className="text-xl font-semibold mb-4">Recruiter / Company Profile</h2>
      <form onSubmit={submit} className="space-y-2">
        <input className="w-full border p-2" value={profile.recruitername} onChange={e=>setProfile({...profile, recruitername: e.target.value})} placeholder="Recruiter name" />
        <input className="w-full border p-2" value={profile.companyName} onChange={e=>setProfile({...profile, companyName: e.target.value})} placeholder="Company" />
        <input className="w-full border p-2" value={profile.recruiterCompanyEmail} onChange={e=>setProfile({...profile, recruiterCompanyEmail: e.target.value})} placeholder="Company email" />
        <input className="w-full border p-2" value={profile.recruiterPhone} onChange={e=>setProfile({...profile, recruiterPhone: e.target.value})} placeholder="Phone" />
        <input className="w-full border p-2" value={profile.companyWebsite} onChange={e=>setProfile({...profile, companyWebsite: e.target.value})} placeholder="Website" />
        <input className="w-full border p-2" value={profile.companyLocation} onChange={e=>setProfile({...profile, companyLocation: e.target.value})} placeholder="Location" />
        <button className="w-full bg-blue-600 text-white p-2 rounded">Save & Continue</button>
      </form>
    </div>
  );
}
