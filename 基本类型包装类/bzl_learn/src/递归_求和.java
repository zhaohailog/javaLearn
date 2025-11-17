public class 递归_求和 {
    // 需求：递归方式，求1-100以内的和
    // 递归思想：逻辑类似，但是规模小，要有出口
    public static void main(String[] args) {
        System.out.println(getSum(100));
    }

    public static int getSum(int max) {
        if (max == 1) {
            return 1;
        }else {
            return max + getSum(max - 1);
        }
    }
}

