package com.example.rabbit;

import com.example.async.TaskPerson;
import com.example.bean.Verdict;
import com.example.toolkit.ConvertHelper;
import com.google.gson.reflect.TypeToken;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * 请求消息监听：解析请求参数，异步查询人员是否存在，返回处理结果
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class Receiver {

    private final Sender sender;
    private final TaskPerson taskPerson;
    private final ConvertHelper convertHelper;

    @RabbitListener(queues = "exam.request")
    public void process(String inputString) {
        Map<String, String> params = convertHelper.fromJson(inputString, new TypeToken<Map<String, String>>() {
        }.getType());
        if (params == null) {
            log.warn("请求消息解析失败。原文：{}", inputString);
            return;
        }

        String iSn = params.get("sn");//唯一编码
        String iIdNum = params.get("id_num");//身份证号

        Boolean b1;
        try {
            CompletableFuture<Boolean> taskB1 = taskPerson.doTaskQuery(iIdNum);
            b1 = taskB1.get();
        } catch (Exception e) {
            log.error("异步查询任务执行失败", e);
            b1 = false;
        }

        log.info("任务执行完成。sn={}，查询={}", iSn, b1);
        Verdict v = new Verdict(iSn);
        v.setStatus_code(0);
        v.setStatus_info("正常");

        //返回结果发送
        sender.send(convertHelper.toJson(v));
    }
}
