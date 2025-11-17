public class 可变参数 {
    public static void main(String[] args) {
        /*
        * 可变参数：
        * 1.JDK5提出的，本质就是个数组；
        * 2.可变参数格式：类型...变量名
        * 3.形参如果有额外的参数，可变参数放在最后
        * */

        // 需求：可变参数获取和
        int sum = getSum(1,1,2,3,4,5,6,7,8,9,10);
        System.out.println(sum);
    }
    public static int getSum(int number,int...arr){
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }
}
