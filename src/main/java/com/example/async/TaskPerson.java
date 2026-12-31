package com.example.async;

import com.example.service.PersonService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.CompletableFuture;

/**
 * 人员查询异步任务
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TaskPerson {

    private final PersonService personService;

    @Async
    @Transactional(readOnly = true)
    public CompletableFuture<Boolean> doTaskQuery(String idNum) {
        Boolean result = personService.existsByIDNum(idNum);
        log.info("异步查询完成。idNum={}，结果={}", idNum, result);
        return CompletableFuture.completedFuture(result);
    }
}
