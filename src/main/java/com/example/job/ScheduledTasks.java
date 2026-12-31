package com.example.job;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 定时任务示例
 */
@Slf4j
@Component
public class ScheduledTasks {

    /**
     * cron表达式：* * * * * *（共6位，使用空格隔开，具体如下）
     * cron表达式：*(秒0-59) *(分钟0-59) *(小时0-23) *(日期1-31) *(月份1-12或是JAN-DEC) *(星期1-7或是SUN-SAT)
     */

    /**
     * 定时卡点计算。每天凌晨 02:00 执行一次
     */
    @Scheduled(cron = "0 0 2 * * *")
    public void autoCardCalculate() {
        log.info("定时卡点计算... {}", LocalDateTime.now());
    }

    /**
     * 心跳更新。启动时执行一次，之后每隔1分钟执行一次
     */
    @Scheduled(fixedRate = 1000 * 60)
    public void heartbeat() {
        log.info("心跳更新... {}", LocalDateTime.now());
    }
}
