package com.example.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 统一响应结果
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Verdict implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    //序列号。主键。
    private String sn;
    //状态码。0:正确；其他：错误；
    private Integer status_code;
    //错误信息。默认为空。
    private String status_info;

    public Verdict(String sn) {
        this(sn, 0, "");
    }
}
