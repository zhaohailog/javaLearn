package com.zhl;

import java.util.ArrayList;

public class _21_集合删除多个相同的元素案例 {
    public static void main(String[] args) {
        // 集合中有多个元素，删除指定值的元素，并打印
        ArrayList<String> list = new ArrayList<>();
        list.add("test");
        list.add("张三");
        list.add("李四");
        list.add("test");
        list.add("test");
        // 如果使用list.remove(E Element)只会删除一个
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            if ("test".equals(s)) { // 如果是变量和常量调用方法，用常量调用，防止出现野指针的问题
                list.remove(i);
                i--; // 删除后要添加i--，删除后会前移
            }
        }
        System.out.println(list);
    }
}
