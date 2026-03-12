package com.example.bookingservice.service.impl;

import com.netflix.discovery.converters.Auto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class RedisService {
    private final RedisTemplate<String,Object> redisTemplate;



    public boolean lockSlot(String key){
        Boolean success= redisTemplate.opsForValue().setIfAbsent(key,"LOCKED", Duration.ofSeconds((30)));

        return Boolean.TRUE.equals(success);
    }

    public void releaseSlot(String key){
        redisTemplate.delete(key);
    }

    public boolean isSlotLocked(String key){
        return redisTemplate.hasKey(key);
    }


}

