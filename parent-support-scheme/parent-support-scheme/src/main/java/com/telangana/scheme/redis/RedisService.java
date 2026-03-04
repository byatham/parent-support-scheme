package com.telangana.scheme.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // Save data
    public void save(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }

    // Save with expiration time
    public void saveWithExpiry(String key, Object value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    // Get data
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    // Delete data
    public Boolean delete(String key) {
        return redisTemplate.delete(key);
    }

    // Check if key exists
    public Boolean hasKey(String key) {
        return redisTemplate.hasKey(key);
    }

    // Set expiration
    public Boolean expire(String key, long timeout, TimeUnit unit) {
        return redisTemplate.expire(key, timeout, unit);
    }

    // Get expiration time
    public Long getExpire(String key) {
        return redisTemplate.getExpire(key);
    }
}