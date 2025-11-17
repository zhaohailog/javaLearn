package com.daohe.domain;
// extends: 继承关键字
// 单继承，可多层次
public class StudentDomain extends Person {

    public StudentDomain() {
    }

    public StudentDomain(String id, String name, int age, String birthday) {
        super(id, name, age, birthday);
    }
}
