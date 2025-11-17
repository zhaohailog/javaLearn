import java.util.Comparator;
import java.util.TreeSet;

public class Treeset的小练习复习 {
    public static void main(String[] args) {
        // 排序规则：
        // 1.能用自然排序的先用自然排序
        // 2.自然排序不能解决的，用比较器排序

        // 需求： 给出几个字符串，根据字符串长度进行排序


        // 方式1：匿名内部类
        TreeSet<String> treeSet = new TreeSet<>(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int result = o1.length() - o2.length();
                return result;
            }
        });
        treeSet.add("a");
        treeSet.add("ab");
        treeSet.add("asds");
        treeSet.add("qwer");

        System.out.println(treeSet);


        // 方式2： Lambada
        TreeSet set = new TreeSet<>((String o1, String o2) -> {
//            int result = o1.length() - o2.length(); // 整数溢出，不严谨
            int result = Integer.compare(o1.length(),o2.length());
            return result;
        });
        set.add("a");
        set.add("ab");
        set.add("asds");
        set.add("qwer");

        System.out.println(set);
    }
}
