import java.util.ArrayList;
import java.util.Iterator;

public class 迭代器遍历删除 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(3);

        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            Integer next = iterator.next();
            if (next == 2) {
                iterator.remove(); // 迭代器指向哪个索引，就删除哪个索引对应的元素。【remove没有参数】
            }
        }
        System.out.println(list);
    }
}
