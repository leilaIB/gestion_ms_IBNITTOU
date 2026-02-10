package com.microservices.utilisateurs.redis;

import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Service;

@Service
public class RedisSubscriber implements MessageListener {
    
    @Override
    public void onMessage(Message message, byte[] pattern) {
        String msg = new String(message.getBody());
        System.out.println("📩 Message reçu de Redis: " + msg);
        // Le message est diffusé à tous les MS automatiquement!
    }
}
