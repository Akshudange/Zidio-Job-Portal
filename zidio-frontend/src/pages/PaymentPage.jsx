import React, { useState } from 'react';
import http from '../api/http';

export default function PaymentPage(){
  const [planId, setPlanId] = useState('');
  const [amount, setAmount] = useState('');

  const pay = async (e)=>{
    e.preventDefault();
    const res = await http.post('/payments/initiate', { planId, amount }).catch(()=>{});
    alert('Payment initiated (mock)');
  };

  return (
    <div className="p-6 max-w-md mx-auto">
      <h2 className="text-xl mb-4">Make Payment</h2>
      <form onSubmit={pay} className="space-y-2">
        <input className="w-full border p-2" placeholder="Plan ID" value={planId} onChange={e=>setPlanId(e.target.value)} />
        <input className="w-full border p-2" placeholder="Amount" value={amount} onChange={e=>setAmount(e.target.value)} />
        <button className="w-full bg-green-600 text-white p-2 rounded">Pay</button>
      </form>
    </div>
  );
}
