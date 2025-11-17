import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class _4Stream流的常见的中间操作方法 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>(List.of("a", "b", "c","c","c"));

        // Stream<T> limit(long maxSize) : 保留前几个
        list.stream().limit(3).forEach(s->System.out.println(s));

       //  Stream<T> skip(long n) : n后面的数据
        list.stream().skip(3).forEach(s -> System.out.println(s));

        // static<T> Stream<T> contact(Stream a,Stream b) : 将两个Stream流进行合并
        ArrayList<String> list1 = new ArrayList<String>(List.of("a", "b", "c"));
        Stream.concat(list1.stream(), list.stream()).forEach(s->System.out.println(s));

        // Stream<T> distinct() : 将Stream流中重复的删除掉[基于hashCode()和equals()两个方法，底层为哈希表]
        list.stream().distinct().forEach(s->System.out.println(s));

    }
}
