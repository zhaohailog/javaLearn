package com.gongchuang.dao.impl;

import com.gongchuang.dao.BookDao;

import java.lang.reflect.Array;
import java.util.*;

public class BookDaoImpl implements BookDao {

//    集合注入：
//    项目中一般不会用，不超过3次。主要是三方框架的需要
//    集合中的元素一般是基本数据类型

    private String[] array;  // 数组
    private List<String> list; // list
    private Set<String> set;
    private Map<String, String> map;
    private Properties properties;

    public void setArray(String[] array) {
        this.array = array;
    }

    public void setList(List<String> list) {
        this.list = list;
    }
    public void setSet(Set<String> set) {
        this.set = set;
    }

    public void setMap(Map<String, String> map) {
        this.map = map;
    }
    public void setProperties(Properties properties) {
        this.properties = properties;
    }

    @Override
    public void save() {
        System.out.println("数组：" + Arrays.toString(this.array));
        System.out.println("集合List：" + Arrays.toString(this.list.toArray()));
        System.out.println("集合Set:" + Arrays.toString(this.set.toArray()));
        System.out.println("集合Map:" + this.map);
        System.out.println("集合Properties:" + this.properties);
    }
}
