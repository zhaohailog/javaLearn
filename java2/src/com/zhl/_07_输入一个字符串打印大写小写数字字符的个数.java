package com.zhl;

import java.util.Scanner;

public class _07_输入一个字符串打印大写小写数字字符的个数 {
    public static void main(String[] args) {
        int bigCharCount=0;
        int smallCharCount=0;
        int numberCharCount=0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String s = scanner.nextLine();
        char[] charArray = s.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            if (c >= 'A' && c <= 'Z') {
                bigCharCount++;
            }else if (c >= 'a' && c <= 'z') {
                smallCharCount++;
            }else if (c >= '0' && c <= '9') {
                numberCharCount++;
            }
        }
        System.out.println("大写字母字符个数：" + bigCharCount);
        System.out.println("小写字母字符个数：" + smallCharCount);
        System.out.println("数字字符个数：" + numberCharCount);
    }
}
