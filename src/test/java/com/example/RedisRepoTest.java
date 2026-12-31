package com.example;

import com.example.domain.Person;
import com.example.repo.PersonRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Redis 仓储集成测试：验证 Hash 结构的保存、查询、删除
 */
@SpringBootTest
class RedisRepoTest {

    @Autowired
    private PersonRepo personRepo;

    @Test
    void saveFindAllDeleteRoundTrip() {
        String idNum = "110101199003077777";
        personRepo.save(new Person(idNum, "李四", "13900139000"));

        Person found = personRepo.find(idNum);
        assertNotNull(found, "Redis 中应能查到该人员");
        assertEquals("李四", found.getName());
        assertEquals("13900139000", found.getPhone());

        assertTrue(personRepo.findAll().size() >= 1, "Hash 中应存在数据");

        personRepo.delete(idNum);
        assertNull(personRepo.find(idNum), "删除后应查不到该人员");
    }
}
