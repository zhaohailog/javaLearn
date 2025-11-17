package com.zhl;

public class _03_字符串内容比较 {
    public static void main(String[] args) {
        // 字符转之间内容比较：
        // equals: 内容序列是否相同
        // equalsIgnoreCase: 内容序列是否相同，不考虑大小写
        String s1 = "abc";
        String s2 = "ABC";
        String s3 = "abc";
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));
        System.out.println(s1.equalsIgnoreCase(s2));
    }
}
