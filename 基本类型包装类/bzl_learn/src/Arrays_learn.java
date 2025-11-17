import java.util.Arrays;

public class Arrays_learn {
    public static void main(String[] args) {
        // Arrays的基本用法：
        // 1.toString: 将数组变成字符串
        int[] intArr = {1,2,3,4,5};
        System.out.println(Arrays.toString(intArr));
        //2.sort: 冒泡排序
        int[] intArr2 = {1,2,3,5,4};
        Arrays.sort(intArr2);
        for (int i = 0; i < intArr2.length; i++) {
            System.out.print(intArr2[i] + " ");
        }
        System.out.println();
        // 3.binarySearch:二分法
        int[] intArr3 = {1,2,3,4,5};
        int index = Arrays.binarySearch(intArr3, 1);
        System.out.println(index);
    }
}
