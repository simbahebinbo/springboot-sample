//package com.example.job;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import java.util.Date;
//
//
//@Component
//public class ScheduledTasks {
//    private Logger logger = LoggerFactory.getLogger(ScheduledTasks.class);
//
//    /**
//     * cron表达式：* * * * * *（共6位，使用空格隔开，具体如下）
//     * cron表达式：*(秒0-59) *(分钟0-59) *(小时0-23) *(日期1-31) *(月份1-12或是JAN-DEC) *(星期1-7或是SUN-SAT)
//     */
//
//    /**
//     * 定时卡点计算。每天凌晨 02:00 执行一次
//     */
//    @Scheduled(cron = "0 0 2 * * *")
//    public void autoCardCalculate() {
//        logger.info("定时卡点计算... " + new Date());
//    }
//
//    /**
//     * 心跳更新。启动时执行一次，之后每隔1分钟执行一次
//     */
//    @Scheduled(fixedRate = 1000 * 60 * 1)
//    public void heartbeat() {
//        logger.info("心跳更新... " + new Date());
//    }
//}
