import java.util.ArrayList;
import java.util.Collection;

public class Collection_learn1 {
    public static void main(String[] args) {
        // 集合的体系关系：
        /*
        *                                             集合
        *
        *              Collection(单列) 【接口】                                        Map(双列)【接口】
        *
        *         List(可重复)【接口】              Set(不可重复)【接口】                  HashMap    TreeMap
        *
        *
        *         ArrayList LinkedList【实现类】   TreeSet HashSet

        * */


        // Collection(单列，接口) 多态思想
        Collection collection = new ArrayList();
        // 常用成员方法
        // 1.add: 添加
        collection.add("aaa");
        collection.add("bbb");
        collection.add("ccc");
        System.out.println(collection);
        System.out.println("-------------------------");
        // 2.remove: 删除
        boolean b = collection.remove("aaa");
        System.out.println(b);
        System.out.println(collection);
        System.out.println("-------------------------");
        // 3.removeif: 根据条件删除
        collection.removeIf( s -> ((String)s).length() == 3);
        System.out.println(collection);
        System.out.println("-------------------------");
        // 4.clear: 清空
        collection.clear();
        System.out.println(collection);
        System.out.println("-------------------------");
        // 5.isEmpty: 判断是否为空
        boolean empty = collection.isEmpty();
        System.out.println(empty);
        System.out.println(collection);
        System.out.println("------------------------");
        // 6.size: 集合长度
        System.out.println(collection.size());

    }
}
