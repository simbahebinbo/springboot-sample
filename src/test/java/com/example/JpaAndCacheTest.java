package com.example;

import com.example.domain.Person;
import com.example.service.PersonRepository;
import com.example.service.PersonService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JPA + 缓存集成测试：依赖 MySQL 与 Druid 连接池
 */
@SpringBootTest
class JpaAndCacheTest {

    //使用本测试类专用的身份证号，避免与 RabbitFlowTest 经由 Receiver 的查询共享缓存键
    private static final String ID_NUM = "420411197804162119";

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private PersonService personService;

    @Test
    void saveAndExistsByIdNum() {
        personRepository.save(new Person(ID_NUM, "张三", "13800138000"));

        assertTrue(personRepository.existsByIdNum(ID_NUM), "JPA existsByIdNum 应返回 true");
        assertEquals(Boolean.TRUE, personService.existsByIDNum(ID_NUM), "PersonService 查询应返回 true");
    }

    @Test
    void notExistsIdNumReturnsFalse() {
        assertEquals(Boolean.FALSE, personService.existsByIDNum("000000000000000000"), "不存在的身份证号应返回 false");
    }
}
