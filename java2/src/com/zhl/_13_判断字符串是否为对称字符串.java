package com.zhl;

import java.util.Scanner;

public class _13_判断字符串是否为对称字符串 {
    public static void main(String[] args) {
        // 判断一个字符串是否为一个对称字符串
        // 就是判断反转后的字符串是否和原字符串是否相等。相等就是，否则不是

        Scanner scanner = new Scanner(System.in);
        System.out.println("输入一个字符串：");
        String s = scanner.nextLine();
        // 先转换为StringBuilder类型，因为有转换方法
        StringBuilder stringBuilder = new StringBuilder(s);
        String reverseStr = stringBuilder.reverse().toString();
        if (s.equals(reverseStr)) {
            System.out.println("是对称字符串");
        } else {
            System.out.println("不是对称字符串");
        }
    }
}
