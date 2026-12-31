//package com.example.bean;
//
//
//import java.io.Serializable;
//
//
//public class Verdict implements Serializable {
//    private static final long serialVersionUID = 1L;
//    //序列号。主键。
//    private String sn;
//    //状态码。0:正确；其他：错误；
//    private Integer status_code;
//    //错误信息。默认为空。
//    private String status_info;
//
//
//    public Verdict() {
//    }
//
//    public Verdict(String sn, Integer status_code, String status_info) {
//        this.sn = sn;
//        this.status_code = status_code;
//        this.status_info = status_info;
//    }
//
//    public Verdict(String sn) {
//        this(sn, 0, "");
//    }
//
//
//    public Integer getStatus_code() {
//        return status_code;
//    }
//
//    public void setStatus_code(Integer status_code) {
//        this.status_code = status_code;
//    }
//
//    public String getStatus_info() {
//        return status_info;
//    }
//
//    public void setStatus_info(String status_info) {
//        this.status_info = status_info;
//    }
//
//    public String getSn() {
//        return sn;
//    }
//
//    public void setSn(String sn) {
//        this.sn = sn;
//    }
//}
//
