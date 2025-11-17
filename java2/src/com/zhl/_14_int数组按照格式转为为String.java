package com.zhl;

public class _14_int数组按照格式转为为String {
    public static void main(String[] args) {
        // 输入一个int数组，将数组按照规则拼接，返回一个字符串

        System.out.println(intArrToString(new int[]{1, 2, 3}));
    }

    public static String intArrToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                sb.append(arr[i]).append("]");
            } else {
                sb.append(arr[i]).append(",");
            }
        }
        return sb.toString();
    }
}
