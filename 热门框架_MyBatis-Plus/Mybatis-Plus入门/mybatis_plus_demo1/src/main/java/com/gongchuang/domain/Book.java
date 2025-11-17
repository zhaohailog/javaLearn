package com.gongchuang.domain;

import com.baomidou.mybatisplus.annotation.TableName;

@TableName("ssm_book")

public class Book {
    private int id;
    private String type;
    private String name;
    private String desription;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesription() {
        return desription;
    }

    public void setDesription(String desription) {
        this.desription = desription;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", desription='" + desription + '\'' +
                '}';
    }
}
