import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Set的基本使用复习 {
    public static void main(String[] args) {
        // Set的特点
        // 1.存储元素不重复
        // 2.存取顺序非必一致
        // 3.无索引获取元素的方式
        Set<String> set = new TreeSet<>();
        set.add("c");
        set.add("a");
        set.add("b");

        // 迭代器遍历
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        // 增强for遍历
        for (String string : set) {
            System.out.println(string);
        }
    }
}
