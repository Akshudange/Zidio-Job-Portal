import React from 'react';
import { Link } from 'react-router-dom';

export default function AdminDashboard(){
  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-4">Admin Dashboard</h1>
      <div className="grid grid-cols-3 gap-4">
        <Link to="/admin/logs" className="p-4 border rounded">Action Logs</Link>
        <Link to="/admin/analytics" className="p-4 border rounded">Analytics</Link>
        <Link to="/admin/users" className="p-4 border rounded">Manage Users</Link>
      </div>
    </div>
  );
}
