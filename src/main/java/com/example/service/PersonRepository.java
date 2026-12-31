package com.example.service;

import com.example.domain.Person;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 人员 JPA 仓储，查询结果走缓存
 */
@CacheConfig(cacheNames = "persons")
public interface PersonRepository extends JpaRepository<Person, Long> {
    @Cacheable
    Boolean existsByIdNum(String idNum);

}
