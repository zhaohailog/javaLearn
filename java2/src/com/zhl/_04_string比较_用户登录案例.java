package com.zhl;

import java.util.Scanner;

public class _04_string比较_用户登录案例 {
    public static void main(String[] args) {
        // 和已知账号密码对比，最多三次登录，每次登录结果需要提示

        String account = "admin";
        String password = "123456";

        Scanner scanner = new Scanner(System.in);
        for (int i = 1; i <= 3; i++) {
            System.out.println("请输入您的账号：");
            String inputAccount = scanner.nextLine();
            System.out.println("请输入您的密码：");
            String inputPassword = scanner.nextLine();
            if (inputAccount.equals(account) && inputPassword.equals(password)) {
                System.out.println("登录成功了");
                break;
            }else {
                if (i == 3){
                    System.out.println("今天的登录次数已经非法！");
                }else{
                    System.out.println("还剩余登录次数:" + (3-i));
                }
            }
        }
    }
}
