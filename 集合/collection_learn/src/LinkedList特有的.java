import java.util.LinkedList;

public class LinkedList特有的 {
    public static void main(String[] args) {

        // LinkedList：底层是链表，查慢，增删快
        LinkedList linkedList = new LinkedList();
        linkedList.add("aaa");
        linkedList.add("bbb");
        linkedList.add("ccc");

        // addFirst: 0索引添加
        linkedList.addFirst("111");
        System.out.println(linkedList);
        // addLast: 最后位置添加
        linkedList.addLast("222");
        System.out.println(linkedList);
        // removeFirst: 删除0索引的元素
        linkedList.removeFirst();
        // removeLast: 删除最后一个元素
        linkedList.removeLast();
        // getFirst: 查询0索引元素
        linkedList.getFirst();
        // getLast: 查询最后一个元素
        linkedList.getLast();
    }
}
