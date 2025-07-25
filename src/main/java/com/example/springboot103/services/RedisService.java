package com.example.springboot103.services;

public interface RedisService {

    <T> void setValue(final String key, T data);

    <T> void setValue(final String key, T data, int expireDuration);

    <T> T getValue(final String key, Class<T> type);

    void deleteByKey(final String key);
}
