# Implementing Redis in Spring Boot Application
## Introduction
This project is a simple Spring Boot application that demonstrates how to integrate Redis as a caching solution. 

## Structure
 - This project contains a class called `Category`. For this moment, is just a POJO (Plain Old Java Object) with some attributes.
 - The main configuration is in the class `RedisConfig`, where we set up the Redis connection factory and the Redis template.
 - The application properties are defined in the `application.properties` file, where we specify the Redis

## Setup
1. Make sure you have Redis installed and running on your local machine or server.

   - For test development, you can use Docker to run a Redis container:
     ```
     docker run --name redis -p 6379:6379 -d redis
     ``` 
     
## Configuration

In redis config class we have:
```java
@Bean
  public RedisConnectionFactory redisConnectionFactory() {
    LettuceConnectionFactory lettuceConnectionFactory = new LettuceConnectionFactory();
    lettuceConnectionFactory.afterPropertiesSet();
    return lettuceConnectionFactory;
  }

  @Bean
  public RedisTemplate<String, Object> redisTemplate() {
    GenericJackson2JsonRedisSerializer serializer = new GenericJackson2JsonRedisSerializer();
    StringRedisSerializer stringSerializer = new StringRedisSerializer();
    RedisTemplate<String, Object> template = new RedisTemplate<>();
    template.setConnectionFactory(redisConnectionFactory());
    template.setHashKeySerializer(stringSerializer);
    template.setKeySerializer(stringSerializer);
    template.setHashValueSerializer(serializer);
    template.setValueSerializer(serializer);
    template.afterPropertiesSet();
    return template;
  }
```
 - LettuceConnectionFactory
   - Lettuce is a Redis Java client that is fully non-blocking. It supports both synchronous and asynchronous communication. Its complex abstractions allow you to scale products easily. 
 - JedisConnectionFactory
   - Jedis is a blazingly small and sane Redis java client. It is a simple, high-performance Redis client written in Java. It is a blocking client that provides a straightforward API for interacting with Redis.

References: https://medium.com/@mukulvashisht1026/cluster-redis-when-to-use-lettuce-over-jedis-library-in-java-5b9097efbc93

 - GenericJackson2JsonRedisSerializer
   - This serializer uses the Jackson library to serialize and deserialize objects to and from JSON format. It is useful for storing complex objects in Redis.
   - Why use GenericJackson2JsonRedisSerializer over JdkSerializationRedisSerializer?
     - The main advantage of using GenericJackson2JsonRedisSerializer is that it produces human-readable JSON data, which can be easily inspected and debugged. In contrast, JdkSerializationRedisSerializer produces binary data that is not human-readable.
     - JSON is a widely used data format that is supported by many programming languages and platforms. This makes it easier to share data between different systems.
     - JSON serialization is generally faster than Java's built-in serialization, especially for complex objects.
     - According to documentation: "we strongly recommend any other message format (such as JSON) instead."
     - References: https://docs.spring.io/spring-data/redis/reference/redis/template.html
 - StringRedisSerializer
   - This serializer is used to serialize and deserialize String keys in Redis. It ensures that the keys are stored as plain strings, which is the most common format for Redis keys.
 
## Application Properties
In the `application.properties` file, you can configure the Redis connection settings:
```
spring.redis.host=localhost
spring.redis.port=6379
```
Make sure to adjust the host and port according to your Redis server configuration.

## Usage
You can use the `RedisTemplate` bean to interact with Redis in your application. Here is an example of how to use it to save and retrieve a `Category` object:

```java@Autowired
private RedisTemplate<String, Object> redisTemplate;
public void saveCategory(Category category) {
    redisTemplate.opsForValue().set("category:" + category.getId(), category);
}   
public Category getCategory(String id) {
    return (Category) redisTemplate.opsForValue().get("category:" + id);
} 
```
In this example, we use the `opsForValue()` method to perform simple key-value operations. You can store a `Category` object with a key in the format `category:{id}` and retrieve it later using the same key.

If you need to set expiration time, use this config.
```java@Autowired
private RedisTemplate<String, Object> redisTemplate;
 public String saveCategory(Category category) {
    String id = UUID.randomUUID().toString();
    category.setId(id);
    String key = "category:" + id;
    redisTemplate.opsForValue().set(key, category, 60, TimeUnit.SECONDS);
    return id;
 }
```