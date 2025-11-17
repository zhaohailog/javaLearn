package com.zhl;

import java.util.Scanner;

public class _10_字符串切割split {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入一个字符串：");
        String str = sc.nextLine();
        String[] strs = str.split(",");
        System.out.println(strs[1] + "..." + strs[0]);
    }
}
