import React, { useEffect, useState } from 'react';
import http from '../api/http';

export default function ChatSupportPage(){
  const [messages, setMessages] = useState([]);
  const [text, setText] = useState('');

  useEffect(()=>{ http.get('/chat/history').then(r=>setMessages(r.data)).catch(()=>{}); },[]);
  const send = async ()=>{ await http.post('/chat/send', { message: text }).catch(()=>{}); setText(''); setMessages(prev=>[...prev, { id: Date.now(), message: text, from: 'me' }]); };

  return (
    <div className="p-6 max-w-2xl mx-auto">
      <h2 className="text-xl mb-4">Chat Support</h2>
      <div className="border p-3 h-64 overflow-y-auto mb-3">
        {messages.map(m=> (<div key={m.id} className="mb-2">{m.from}: {m.message}</div>))}
      </div>
      <div className="flex gap-2">
        <input value={text} onChange={e=>setText(e.target.value)} className="flex-1 border p-2" />
        <button onClick={send} className="bg-blue-600 text-white p-2 rounded">Send</button>
      </div>
    </div>
  );
}
