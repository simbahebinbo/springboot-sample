package com.example.toolkit;

import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

import java.nio.charset.StandardCharsets;

/**
 * 转换工具：字节与字符串、对象与 JSON 之间的转换
 */
@Slf4j
public final class ConvertUtil {

    private static final Gson GSON = new Gson();

    private ConvertUtil() {
    }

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
}
