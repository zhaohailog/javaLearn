public class _String转int案例 {
    public static void main(String[] args) {
        // 需求： 将字符串为“23 43 56 43 23”的字符串的数字取出放入一个int数组中，遍历打印；
        // 思路步骤：
        // 1.字符串对象接收
        String s = "23 43 56 43 23";
        // 2.使用字符串的成员方法split获取对应字符串的数组
        String[] stringArray = s.split(" ");
        // 3.创建int类型的长度和字符串数组相同的数组
        int[] intArray = new int[stringArray.length];
        // 4.遍历字符串数组并装入int数组中
        for (int i = 0; i < stringArray.length; i++) {
            intArray[i] = Integer.parseInt(stringArray[i]);
        }
        // 5.遍历int数组
        for (int i = 0; i < intArray.length; i++) {
            System.out.println(intArray[i]);
        }
    }
}
