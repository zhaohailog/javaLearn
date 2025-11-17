public class 递归_阶乘 {
    public static void main(String[] args) {
        int result = getJC(5);
        System.out.println(result);
    }

    private static int getJC(int i) {
        if (i == 1){
            return 1;
        }else {
            return i*getJC(i-1);
        }
    }
}
