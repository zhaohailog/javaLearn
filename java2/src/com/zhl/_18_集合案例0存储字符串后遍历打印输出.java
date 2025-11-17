package com.zhl;

import java.util.ArrayList;

public class _18_集合案例0存储字符串后遍历打印输出 {
    public static void main(String[] args) {
        // 需求：一个集合类的对象中存储N个字符串对象，循环获取并打印

        // 1、无参构造创建一个集合类
        ArrayList<String> list = new ArrayList<>();
        // 2、添加字符串元素
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        list.add("e");
        // 3、循环打印
        for (int i = 0; i < list.size(); i++) {
            String temp = list.get(i);
            System.out.println(temp);
        }
    }
}
