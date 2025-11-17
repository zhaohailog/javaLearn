import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class _3Stream流 {

    public static void main(String[] args) {
        // filter方法：
        // 内部是一个Predicate接口的一个抽象方法test()
        // test()方法返回boolean，如果为true则数据保留，否则删除

        ArrayList<String> list = new ArrayList<>(List.of("a", "b", "c"));
        // 匿名内部类的方式
        list.stream().filter(new Predicate<String>() {
            @Override
            public boolean test(String s) {
                boolean result = s.length() == 3;
                return result;
            }
        });
        // Lambda方式 因为Predicate接口只有一个抽象方法,可以用Lambda方式实现
        list.stream().filter((String s) -> {
            boolean result = s.length() == 3;
            return result;
        });

        // Lambda简化 参数一个（小括号和类型省略，方法体只有一行，{}和return,；都可以省略）
        list.stream().filter(s -> s.length() == 3);
    }
}
