import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class _5Stream流方法的常见终结方法 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>(List.of("zhangsan","lisi","wangwu","zhaoliu"));
        // void forEach(Consumer action) : 形参为Consumer接口，接口中有个accept(T t)方法，循环
        // 获取Stream流中的数据，进行操作

        // 匿名内部类
        list.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        // Lambda
        list.forEach((String s) -> {
            System.out.println(s);
        });
        list.forEach(s -> System.out.println(s));


        // long count() : 获取Stream流的长度
        long count = list.stream().count();
        System.out.println(count);

    }
}
