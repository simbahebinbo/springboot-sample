//package com.example.config;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.redis.connection.RedisConnectionFactory;
//import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.data.redis.serializer.StringRedisSerializer;
//
//@Configuration
//public class RedisConfig
//{
//    @Value("${spring.redis.host}")
//    private String host;
//
//    @Value("${spring.redis.port}")
//    private int port;
//
//    @Bean
//    JedisConnectionFactory jedisConnectionFactory()
//    {
//        JedisConnectionFactory connectionFactory = new JedisConnectionFactory();
//        connectionFactory.set
//        return new JedisConnectionFactory();
//    }
//
//    @Bean
//    @Autowired
//    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory)
//    {
//        RedisTemplate<String, Object> template = new RedisTemplate<String, Object>();
//        template.setConnectionFactory(factory);
//        template.setKeySerializer(new StringRedisSerializer());
//        return template;
//    }
//}