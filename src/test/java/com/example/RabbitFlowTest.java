package com.example;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * RabbitMQ 端到端集成测试：发布请求消息，等待监听器处理后从响应队列取回结果
 */
@SpringBootTest
class RabbitFlowTest {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Test
    void requestResponseEndToEnd() {
        String sn = "test-sn-" + System.currentTimeMillis();
        String request = "{\"sn\": \"" + sn + "\", \"id_num\": \"420411197804162117\"}";

        //清空响应队列，保证断言确定性
        rabbitTemplate.execute(channel -> {
            channel.queuePurge("exam.response");
            return null;
        });

        rabbitTemplate.convertAndSend("exam_request", "exam.request", request);

        Object response = null;
        for (int i = 0; i < 20 && response == null; i++) {
            response = rabbitTemplate.receiveAndConvert("exam.response", 1000);
        }

        assertNotNull(response, "未在超时时间内收到响应消息");
        String json = (String) response;
        assertTrue(json.contains("\"sn\":\"" + sn + "\""), "响应应包含请求的序列号：" + json);
        assertTrue(json.contains("\"status_code\":0"), "响应状态码应为 0：" + json);
    }
}
