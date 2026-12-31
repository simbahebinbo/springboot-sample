package com.example.repo;

import com.example.domain.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * 人员 Redis 仓储实现，使用 Hash 结构存储
 */
@Repository
@RequiredArgsConstructor
public class PersonRepoImpl implements PersonRepo {

    private static final String KEY = "Person";

    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public void save(Person person) {
        this.redisTemplate.opsForHash().put(KEY, person.getIdNum(), person);
    }

    @Override
    public Person find(String idNum) {
        return (Person) this.redisTemplate.opsForHash().get(KEY, idNum);
    }

    @Override
    public Map<Object, Object> findAll() {
        return this.redisTemplate.opsForHash().entries(KEY);
    }

    @Override
    public void delete(String idNum) {
        this.redisTemplate.opsForHash().delete(KEY, idNum);
    }
}
