package com.zhl;

public class _01_Stirng构建的4种方式
{
    public static void main(String[] args) {
        /*
        * String构造方法：
        * 1. new String() : 此构建方法创建的string对象为空字符串
        * 2. new String("abc") : 此构建方法创建的stirng对象就是传入的
        * 3. new String(char[] chs) : 字符数组，串起来的
        * 4. Stirng="abc"
        *
        * */

        String s = new String();
        String s1 = new String("abc");
        String s2 = new String( new char[] {'a','b','c'} );
        String s3 = "abc";
        System.out.println(s + "," + s1 + "," + s2 + "," + s3);
    }
}
