public class 冒泡排序 {

    // 冒泡排序：
    //          概念：数组中两两对比，大的右边，小的左边
    //          次数：数组长度n-1次
    public static void main(String[] args) {
        int[] intArr = {7,3,2,4,1};
        bubbleSort(intArr);
    }

    private static void bubbleSort(int[] arr) {
        // 外层控制次数
        for (int i = 0; i < arr.length - 1; i++) {
            // 内层交换
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
