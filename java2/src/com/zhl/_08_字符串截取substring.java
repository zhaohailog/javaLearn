package com.zhl;

import java.util.Scanner;

public class _08_字符串截取substring {
    public static void main(String[] args) {
        /*
        *  需求： 以字符串的方式键盘输入一个手机号，输出屏蔽后的手机号
        *  结果： 139****9760
        *
        *  分析
        *  1、用Scanner的方式接收键盘输入的手机号字符串
        *  2、截取前三位
        *  3、截取后四位
        *  4、拼接
        *
        * */

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个11位的手机号：");
        // 1、用Scanner的方式接收键盘输入的手机号字符串
        String s = scanner.nextLine();
        // 2、截取前三位
        String start = s.substring(0,3);
        // 3、截取后四位
        String end = s.substring(7);
        //  4、拼接
        System.out.println(start + "****" + end);
    }
}
