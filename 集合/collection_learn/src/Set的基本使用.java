import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Set的基本使用 {
    public static void main(String[] args) {
        /*
        *   Set的特点：
        *   1.元素不可重复
        *   2.存取顺序不相同
        *   3.无索引。不可通过索引增删改查
        *
        *
        * */

        Set<String> set = new TreeSet<>();
        set.add("a");
        set.add("b");
        set.add("b");
        set.add("c");
        // 增强for 迭代器遍历
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            String next = iterator.next();
            System.out.println(next);

        }
        System.out.println("--------------------------");
        for (String s : set) {
            System.out.println(s);
        }
    }
}
