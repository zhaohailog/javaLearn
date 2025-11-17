import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class 迭代器的基本使用 {
    public static void main(String[] args) {

        // iterator:迭代器，迭代器是集合专有的遍历对象工具

        Collection collection = new ArrayList();
        collection.add("a");
        collection.add("b");
        collection.add("c");
        collection.add("d");

        Iterator iterator = collection.iterator();
        // hasNext: 当前索引是否有元素可取出
        // next: 当前索引位置的元素 + 索引下移
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
