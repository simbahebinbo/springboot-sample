package com.example;

import com.example.async.TaskPerson;
import com.example.domain.Person;
import com.example.service.PersonRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 异步任务集成测试：验证 @Async 生效并返回结果
 */
@SpringBootTest
class AsyncTaskTest {

    //使用本测试类专用的身份证号，避免与其他测试的缓存键相互影响
    private static final String ID_NUM = "420411197804162118";

    @Autowired
    private TaskPerson taskPerson;

    @Autowired
    private PersonRepository personRepository;

    @Test
    void doTaskQueryReturnsAsyncResult() {
        personRepository.save(new Person(ID_NUM, "王五", "13700137000"));

        CompletableFuture<Boolean> future = taskPerson.doTaskQuery(ID_NUM);

        Boolean result = assertDoesNotThrow(() -> future.get(10, TimeUnit.SECONDS), "异步任务不应抛出异常");
        assertNotNull(result, "异步任务应返回结果");
        assertEquals(Boolean.TRUE, result, "已存在的身份证号查询结果应为 true");
    }
}
