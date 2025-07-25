package com.example.springboot103.services.Impls;

import com.example.springboot103.services.RedisService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.micrometer.common.util.StringUtils;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class RedisServiceImpl implements RedisService {

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public <T> void setValue(String key, T data) {
        try{
            String jsonData = objectMapper.writeValueAsString(data);

            redisTemplate.opsForValue().set(key, jsonData);
        } catch (JsonProcessingException e){
            log.error("Error serializing data to JSON for key: {}", key, e);
        }
    }

    @Override
    public <T> void setValue(String key, T data, int expireDuration) {
        try{
            String jsonData = objectMapper.writeValueAsString(data);
            redisTemplate.opsForValue().set(key, jsonData, expireDuration, TimeUnit.SECONDS);
        } catch (JsonProcessingException e){
            log.error("Error serializing data to JSON for key: {}", key, e);
        }
    }

    @Override
    public <T> T getValue(String key, Class<T> type) {
        T t = null;
        try{
            String jsonData = redisTemplate.opsForValue().get(key);
            if (StringUtils.isNotEmpty(jsonData)) {
                t = objectMapper.readValue(jsonData, type);
            }
        } catch (JsonProcessingException e) {
            log.error("Error retrieving value for key: {}", key, e);
        }
        return t;
    }

    @Override
    public void deleteByKey(@NotNull String key) {
        redisTemplate.delete(key);
    }
}
