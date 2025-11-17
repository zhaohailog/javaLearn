package com.zhl;

public class _02_String对象的对比地址 {

    public static void main(String[] args) {
        // new出来的stirng的对象地址不同
        // 直接引号创建的string对象，先从字符串常量池中找，找不到创建，否则直接复用

        String s1 = "abc";
        String s2 = "abc";
        System.out.println(s1 == s2); // true

        char[] chrs = {'a','b','c'};
        String s3 = new String(chrs);
        String s4 = new String(chrs);
        System.out.println(s1 == s4); // false
    }
}
