package com.gongchuang.domain;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
// hobies是properties文件中的值
@ConfigurationProperties("hobbies")
public class Like {
    private String name;
    private Integer count;
    private String[] types;

    public Like() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public String[] getTypes() {
        return types;
    }

    public void setTypes(String[] types) {
        this.types = types;
    }

    @Override
    public String toString() {
        return "Like{" +
                "name='" + name + '\'' +
                ", count=" + count +
                ", types=" + Arrays.toString(types) +
                '}';
    }
}
