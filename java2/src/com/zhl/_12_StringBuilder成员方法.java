package com.zhl;

public class _12_StringBuilder成员方法 {
    public static void main(String[] args) {
        /*
        *  1、public StringBuild append(任意类型) : 拼接，返回对象本身
        *  2、public StringBuild reverse() : 反转
        *  3、public int length() : 可变字符串长度
        *  4、public String toString() : 转换为Stirng类型
        * */

        StringBuilder sb=new StringBuilder();

        // 链式方程：方法返回对象，可继续调用方法
        System.out.println(sb.append("hello").append("dd"));
        // 2、public StringBuild reverse() : 反转
        System.out.println(sb.reverse());
        // 3、public int length() : 可变字符串长度
        System.out.println(sb.length());
        // 4、public String toString() : 转换为Stirng类型
        System.out.println(sb.toString());

    }
}
