package com.example.repo;

import com.example.domain.Person;

import java.util.Map;

/**
 * 人员 Redis 仓储接口
 */
public interface PersonRepo {
    void save(Person person);

    Person find(String idNum);

    Map<Object, Object> findAll();

    void delete(String idNum);
}
