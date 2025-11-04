
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

const connectWebSocket = () => {
  const socket = new SockJS('http://localhost:8080/ws'); // match backend endpoint
  const client = new Client({
    webSocketFactory: () => socket,
    debug: (str) => console.log(str),
    reconnectDelay: 5000,
  });

  client.onConnect = () => {
    console.log('Connected to WebSocket!');

    // Example: subscribe to a topic
    client.subscribe('/topic/messages', (message) => {
      console.log('Received message:', message.body);
    });
  };

  client.activate();
};

export default connectWebSocket;
