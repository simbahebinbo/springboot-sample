//package com.example.domain;
//
//import javax.persistence.*;
//import java.io.Serializable;
//
//
//@Entity
//@Table(name = "person")
//public class Person implements Serializable {
//    private static final long serialVersionUID = 1L;
//    //主键
//    @Id
//    @GeneratedValue
//    private Long id;
//    @Column
//    private String idNum;// VARCHAR(255)	身份证号
//    @Column
//    private String name;// VARCHAR(255)	    姓名
//    @Column
//    private String phone;// VARCHAR(255)	手机号
//
//
//    Person() {
//    }
//
//    public Person(String idNum, String name, String phone) {
//        this.idNum = idNum;
//        this.name = name;
//        this.phone = phone;
//    }
//
//    public String getIdNum() {
//        return idNum;
//    }
//
//    public void setIdNum(String idNum) {
//        this.idNum = idNum;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//}
