package com.zhl;

import java.util.ArrayList;

public class _17_集合类常用成员方法 {
    public static void main(String[] args) {
        // 增： add(E element)  add(int index, Element)
        // 删： remove(E Element),返回是否删除成功    remove(int index),返回索引位置删除的元素
        // 改： set(int index, E element), 替换掉对应位置的元素，返回被替换的元素
        // 查： get(int index), 查询索引位置的元素，返回查询的对应的元素

        // size() 返回集合类对象的长度

        ArrayList<String> list = new ArrayList();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        list.add("e");

        // 改
        String setStr = list.set(1, "z");
        System.out.println(setStr);
        System.out.println(list);

        // 查
        String cha = list.get(3);
        System.out.println(cha);
        System.out.println(list);
        System.out.println(list.size());



    }
    // 删除
    public static void remoTest(){
        ArrayList<String> list = new ArrayList();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        list.add("e");


        boolean a = list.remove("a");
        String b = list.remove(1);

        System.out.println(a + "..." + b);
        System.out.println(list);
    }
}
