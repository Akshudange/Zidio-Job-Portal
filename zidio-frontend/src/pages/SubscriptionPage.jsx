import React, { useEffect, useState } from 'react';
import http from '../api/http';

export default function SubscriptionPage(){
  const [plans, setPlans] = useState([]);
  useEffect(()=>{ http.get('/subscription/plans').then(r=>setPlans(r.data)).catch(()=>{}); },[]);

  const subscribe = async (planId)=>{ await http.post('/subscription/subscribe', { planId }).catch(()=>{}); alert('Subscribed (mock)'); };

  return (
    <div className="p-6 max-w-3xl mx-auto">
      <h2 className="text-xl mb-4">Subscription Plans</h2>
      <div className="grid grid-cols-3 gap-4">
        {plans.map(p=> (
          <div key={p.id} className="border p-3 rounded">
            <div className="font-semibold">{p.name}</div>
            <div className="text-sm">{p.duration} - {p.price}</div>
            <button onClick={()=>subscribe(p.id)} className="mt-2 bg-green-600 text-white p-2 rounded">Subscribe</button>
          </div>
        ))}
      </div>
    </div>
  );
}
