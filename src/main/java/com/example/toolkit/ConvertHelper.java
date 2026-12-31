package com.example.toolkit;

import com.google.gson.Gson;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;

/**
 * 转换工具：字节与字符串、对象与 JSON 之间的转换
 */
@Component
public class ConvertHelper {

    private static final Gson GSON = new Gson();

    public String utf8ToString(byte[] data) {
        return IOUtils.toString(data, StandardCharsets.UTF_8.name());
    }

    public String toJson(Object value) {
        return GSON.toJson(value);
    }

    public <T> T fromJson(String json, Class<T> type) {
        if (StringUtils.isBlank(json)) {
            return null;
        }
        return GSON.fromJson(json, type);
    }

    public <T> T fromJson(String json, Type type) {
        if (StringUtils.isBlank(json)) {
            return null;
        }
        return GSON.fromJson(json, type);
    }
}
