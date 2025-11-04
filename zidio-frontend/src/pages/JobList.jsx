import React, { useEffect, useState } from 'react';
import http from '../api/http';
import { Link } from 'react-router-dom';

export default function JobList(){
  const [jobs, setJobs] = useState([]);
  useEffect(()=>{ http.get('/jobposts').then(r=>setJobs(r.data)).catch(()=>{}); },[]);

  return (
    <div className="p-6 max-w-3xl mx-auto">
      <h2 className="text-xl mb-4">Open Jobs</h2>
      <div className="space-y-3">
        {jobs.map(j => (
          <div key={j.id} className="border p-3 rounded">
            <h3 className="font-semibold">{j.title}</h3>
            <p className="text-sm">{j.description}</p>
            <div className="mt-2 flex gap-2">
              <Link to={`/application?jobId=${j.id}`} className="px-3 py-1 border rounded">Apply</Link>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
