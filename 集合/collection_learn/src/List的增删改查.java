import java.util.ArrayList;
import java.util.List;

public class List的增删改查 {
    public static void main(String[] args) {
        // ArrayList: 底层是数组，查快，增删慢
        List<String> list = new ArrayList<String>();
        list.add("a");
        list.add("b");
        list.add("c");
        // add: 增加
        list.add("d");
        list.add(0, "p");
        System.out.println(list);
        System.out.println("--------------------------");
        // remove: 删除
        boolean b = list.remove("a"); // 删除第一个出现的，返回是否成功
        System.out.println(b);
        System.out.println(list);
        String remove = list.remove(1); // 删除指定索引的元素，返回对应删除的元素
        System.out.println(remove);
        System.out.println(list);
        System.out.println("--------------------------");
        // set: 修改
        String e = list.set(0, "e");// 修改指定索引的元素,返回修改后的元素
        System.out.println(e);
        System.out.println(list);
        System.out.println("--------------------------");
        // get: 查
        System.out.println(list.get(0)); // 查找对应索引的元素，返回元素值
    }
}
