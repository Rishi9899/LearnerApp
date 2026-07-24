package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.serializer.RedisSerializationContext;
//import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer.*;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import com.example.demo.entity.Learner;

@Configuration
public class RedisConfig {

    @Bean
    public RedisCacheConfiguration cacheConfiguration() {

        Jackson2JsonRedisSerializer<Learner> serializer =
                new Jackson2JsonRedisSerializer<>(Learner.class);

        return RedisCacheConfiguration.defaultCacheConfig()
                .serializeValuesWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(serializer)
                );
    }
}