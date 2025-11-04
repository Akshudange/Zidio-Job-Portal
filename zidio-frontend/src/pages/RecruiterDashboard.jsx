import React from 'react';
import { Link } from 'react-router-dom';

export default function RecruiterDashboard(){
  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-4">Recruiter Dashboard</h1>
      <div className="grid grid-cols-3 gap-4">
        <Link to="/recruiter/post-job" className="p-4 border rounded">Post Job</Link>
        <Link to="/recruiter/my-jobs" className="p-4 border rounded">My Jobs</Link>
        <Link to="/recruiter/applicants" className="p-4 border rounded">Applicants</Link>
      </div>
    </div>
  );
}
