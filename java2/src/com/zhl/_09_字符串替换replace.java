package com.zhl;

import java.util.Scanner;

public class _09_字符串替换replace {
    /*
    * 需求： 以键盘输入的方式，接收一个字符串，将TMD替换掉，换成***
    *
    * 思路：
    * 1、Scanner方式接收输入内容；
    * 2、用 String replace(CharSequence target,CharSequence placement)方法进行替换
    * 3、将结果进行打印
    * */

    public static void main(String[] args) {
        // 1、Scanner方式接收输入内容；
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String s = scanner.nextLine();
        // 2、用 String replace(CharSequence target,CharSequence placement)方法进行替换
        String ss = s.replace("TMD", "***");
        // 3、将结果进行打印
        System.out.println(ss);
    }

}
