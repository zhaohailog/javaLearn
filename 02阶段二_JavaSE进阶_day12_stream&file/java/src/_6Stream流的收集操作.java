import java.util.ArrayList;

public class _6Stream流的收集操作 {
    public static void main(String[] args) {
        // Stream的收集操作
        // 练习：
        // 创建一个集合，保存1，2，3，4，,5，,6，,7，,8，,9，10
        // 通过Stream流，将奇数去除，留下偶数，并打印

        // Stream流的操作，并不能改变集合，数组等数据源的数据

        ArrayList<Integer> list = new ArrayList<>();
        for (int l = 1; l <= 10; l++) {
            list.add(l);
        }
        list.stream().filter(integer -> integer % 2 == 0).forEach(integer -> System.out.println(integer));

        System.out.println("----------------");
        for (Integer i : list) {
            System.out.println(i);
        }
    }
}
