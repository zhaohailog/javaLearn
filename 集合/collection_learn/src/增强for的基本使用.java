import java.util.ArrayList;

public class 增强for的基本使用 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        // 增强for:
        // 1.变量类型为集合或者数组中的元素的类型
        // 2.变量是一种代号，每次循环依次代表集合或者数组中的元素
        // 3.：和：后面的为需要遍历的集合或数组
        for ( int i : list) {
            System.out.println(i);
        }
    }
}
