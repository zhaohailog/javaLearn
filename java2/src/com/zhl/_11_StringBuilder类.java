package com.zhl;

public class _11_StringBuilder类 {
    public static void main(String[] args) {
        // stringBuilder : 可变的字符串类，可以看成一个容器
        // 作用：操作字符串效率高
        // 构造方法：
        // 1、public StringBuilder()
        // 2、public StringBuilder(String str)
        StringBuilder stringBuilder = new StringBuilder();
        System.out.println(stringBuilder);
        StringBuilder stringBuilder1 = new StringBuilder("abc");
        System.out.println(stringBuilder1);
    }
}
