package com.microservices.utilisateurs.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Service;

@Service
public class RedisPublisher {
    
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    
    @Autowired
    private ChannelTopic topic;
    
    public void publish(String message) {
        redisTemplate.convertAndSend(topic.getTopic(), message);
        System.out.println("📤 Message publié vers Redis: " + message);
    }
}
