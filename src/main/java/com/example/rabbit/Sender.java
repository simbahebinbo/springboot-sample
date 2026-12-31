package com.example.rabbit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/**
 * 消息发送
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class Sender {

    private final RabbitTemplate rabbitTemplate;

    public void send(String context) {
        log.info("Sender : {}", context);
        this.rabbitTemplate.convertAndSend("exam_response", "exam.response", context);
    }
}
