package com.zidio_connection_Service;

import org.springframework.stereotype.Service;

@Service

public class ChatSupportService {

    public void logConnection(String message){
        System.out.println("WebSocket log:"+ message);
    }
}
