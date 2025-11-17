package com.zhl;

import java.util.ArrayList;

public class _16_集合类_ArrayList {
    public static void main(String[] args) {
        // 集合类： 大小可变的数组实现
        // 添加元素： add(E element)、 add(Int index, E element)
        // 构造方法 new ArrayList() 默认10个
        // JDK8往后，new 的泛型可以省略
        ArrayList<String> list = new ArrayList();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        System.out.println(list);
        // add(int index, E element) 插入到某个为止。注意越界问题
        list.add(0,"e");
        System.out.println(list);

    }
}
