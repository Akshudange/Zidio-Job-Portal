import React from 'react';
import { Link } from 'react-router-dom';

export default function JobseekerDashboard(){
  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-4">Jobseeker Dashboard</h1>
      <div className="grid grid-cols-3 gap-4">
        <Link to="/jobs" className="p-4 border rounded">Browse Jobs</Link>
        <Link to="/applications" className="p-4 border rounded">My Applications</Link>
        <Link to="/courses" className="p-4 border rounded">Courses</Link>
      </div>
    </div>
  );
}
