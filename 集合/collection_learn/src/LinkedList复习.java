import java.util.Iterator;
import java.util.LinkedList;

public class LinkedList复习 {
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList();
        linkedList.add("aaa");
        linkedList.add("bbb");
        linkedList.add("ccc");

        // 遍历
        // 普通遍历
        for (int i = 0; i < linkedList.size(); i++) {
            String s = linkedList.get(i);
            System.out.println(s);
        }
        System.out.println("-------------------");
        // 迭代器遍历
        Iterator<String> iterator = linkedList.iterator();
        while (iterator.hasNext()) {
            String s = iterator.next();
            System.out.println(s);
        }
        System.out.println("-------------------");
        // 增强for遍历
        for (String s : linkedList) {
            System.out.println(s);
        }
    }
}
