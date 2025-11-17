import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

public class _2Stream流 {
    public static void main(String[] args) {
        /*
         *  单列： 通过stream()
         *
         *  双列： 通过keySet() entrySet()
         *
         *  数组： Arrays.stream()
         *
         *  同种数据类型的多个数据：  Stream.of(T...t)
         *
         * */

        // 单列
        ArrayList<String> list = new ArrayList<>(List.of("1", "2", "3", "4", "5", "6", "7", "8", "9"));
        list.stream().forEach(System.out::println);

        System.out.println("-----------");

        // 双列
        HashMap<String, Integer> map = new HashMap<>();
        map.put("zhangsan", 23);
        map.put("lisi", 22);
        map.put("wangwu", 20);
        map.put("c", 90);
        // keySet(): 将双列中的key放在集合中
        map.keySet().stream().forEach(s -> System.out.println(s));
        // entrySet(): 将双列中的键值对对象放在集合中
        map.entrySet().stream().forEach(e -> System.out.println(e));

        System.out.println("-----------");

        // 同种数据类型的多个数据
        Stream.of(1, 2, 3, 4, 5, 6).forEach(s -> System.out.println(s));

        System.out.println("-----------");

        // 数组
        int[] array = {1, 2, 3, 4, 5, 6};
        Arrays.stream(array).forEach(s -> System.out.println(s));
    }
}
