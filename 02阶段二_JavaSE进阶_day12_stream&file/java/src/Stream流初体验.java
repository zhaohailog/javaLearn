import java.util.ArrayList;
import java.util.List;

public class Stream流初体验 {

    public static void main(String[] args) {
        /*
         *  需求：将"张翠山","张三丰","张德凯","张二麻子","李云龙",保存在一个集合中
         *  再将姓张的保存在集合中，再将集合中长度为三的保存在集合中，打印
         * */

        ArrayList<String> list1 = new ArrayList<>(List.of("张翠山", "张三丰", "张德凯", "张二麻子", "李云龙"));
        // 方式一：普通方式
        ArrayList<String> list2 = new ArrayList<>();
        for (String s : list1) {
            if (s.startsWith("张")) {
                list2.add(s);
            }
        }

        ArrayList<String> list3 = new ArrayList<>();
        for (String s : list2) {
            if (s.length() == 3) {
                list3.add(s);
            }
        }

        for (String s : list3) {
            System.out.println(s);
        }
        System.out.println("===============");
        // 方式二： Stream流的方式
        list1.stream().filter(s -> s.startsWith("张")).filter(s -> s.length() == 3).forEach(s -> System.out.println(s));

    }
}
