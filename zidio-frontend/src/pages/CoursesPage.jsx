import React, { useEffect, useState } from 'react';
import http from '../api/http';

export default function CoursesPage(){
  const [courses, setCourses] = useState([]);
  useEffect(()=>{ http.get('/courses').then(r=>setCourses(r.data)).catch(()=>{}); },[]);
  return (
    <div className="p-6 max-w-3xl mx-auto">
      <h2 className="text-xl mb-4">Courses</h2>
      <div className="space-y-3">
        {courses.map(c=> (
          <div key={c.id} className="border p-3 rounded">{c.name} <div className="text-sm">{c.description}</div></div>
        ))}
      </div>
    </div>
  );
}
