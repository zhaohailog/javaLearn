public class _二分查找法 {

    // 二分查找：
    // 满足条件：递增的，int long float double的数组
    // 需求： 查找数组，获取值为3的索引。不存在放回-1
    public static void main(String[] args) {
        int[] intArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int number = 11;

        int position = getNumber(intArr, number);
        System.out.println(position);
    }

    public static int getNumber(int[] intArr, int number) {
        int min = 0;
        int max = intArr.length - 1;
        while (min <= max) {
            int mid = min + max >> 1; // 中
            if (intArr[mid] > number) {
                max = mid - 1;
            } else if (intArr[mid] < number) {
                min = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

}
