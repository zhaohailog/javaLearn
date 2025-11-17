import java.util.ArrayList;

public class 集合的删除 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(3);
        for (int i = 0; i < list.size(); i++) {
            int temp = list.get(i);
            if (temp == 2) {
                list.remove(i);
                i--; // 元素重复相连的集合，注意
            }
        }
        System.out.println(list);

    }
}
