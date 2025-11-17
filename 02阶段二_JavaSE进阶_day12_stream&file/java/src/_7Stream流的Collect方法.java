import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class _7Stream流的Collect方法 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }
        list.add(10);
        list.add(10);
        list.add(10);
        list.add(10);
        list.add(10);
        // R Collect(Collect collect) : 负责数据的收集
        // public static<T> Collector toList() : 转换为List集合
        List<Integer> list1 = list.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
        System.out.println(list1);

        System.out.println("-----------------------------");
        // public static<T> Collector toSet() : 转换为Set集合
        Set<Integer> collect = list.stream().filter(e -> e % 2 == 0).collect(Collectors.toSet());
        System.out.println(collect);

    }
}
