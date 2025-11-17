import java.util.HashSet;
import java.util.Iterator;

public class HashSet的基本使用 {
    public static void main(String[] args) {
        // HashSet:
        // 1、底层为哈希表
        // 2、存取顺序不统一
        // 3、无索引方法
        // 4、不能保存相同的数据

        HashSet<String> set = new HashSet<>();
        set.add("Objective-C");
        set.add("Swift");
        set.add("Java");
        set.add("Kotlin");
        set.add("JavaScript");
        set.add("TypeScript");
        set.add("Dart");

        // 迭代器遍历
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            String s = iterator.next();
            System.out.println(s);

        }

        // 增强for遍历
        for (String s : set) {
            System.out.println(s);
        }
    }
}
