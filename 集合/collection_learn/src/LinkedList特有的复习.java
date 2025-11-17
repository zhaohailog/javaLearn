import java.util.LinkedList;

public class LinkedList特有的复习 {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("aaa");
        linkedList.add("bbb");
        linkedList.add("ccc");

        // addFirst: 0索引位置添加元素
        // addLast: 最后位置添加元素
        // getFirst: 查询0索引的元素，返回
        // getLast: 查询最后的元素，返回
        // removeFirst: 删除0索引的元素，返回
        // removeLast: 删除最后的元素，返回

//        z_addLast(linkedList);
//        z_getFirst(linkedList);
//        z_getLast(linkedList);
//        z_removeFirst(linkedList);
        z_removeLast(linkedList);
    }
    private static void z_removeLast(LinkedList linkedList) {
        Object removeLast = linkedList.removeLast();
        System.out.println(removeLast);
        System.out.println(linkedList);
    }
    private static void z_removeFirst(LinkedList linkedList) {
        Object removeFirst = linkedList.removeFirst();
        System.out.println(removeFirst);
        System.out.println(linkedList);
    }
    private static void z_getLast(LinkedList linkedList) {
        Object last = linkedList.getLast();
        System.out.println(last);
    }
    private static void z_getFirst(LinkedList linkedList) {
        Object first = linkedList.getFirst();
        System.out.println(first);
    }
    private static void z_addLast(LinkedList linkedList) {
        linkedList.addLast("jjj");
        System.out.println(linkedList);
    }

    private static void z_addFirst(LinkedList linkedList) {
        linkedList.addFirst("jjj");
        System.out.println(linkedList);
    }
}
