import java.util.ArrayList;
import java.util.stream.Stream;

public class _8Stream流的小练习 {
    public static void main(String[] args) {
        // 两个ArrayList,每个添加六个演员
        // 1.男演员3个字的前两个
        // 2.女演员姓杨的，只要第一个除外的
        // 3.合并
        // 4.将元素作为一个类的构造参数，遍历打印

        ArrayList<String> list = new ArrayList<>();
        list.add("刘也");
        list.add("张三丰");
        list.add("王八");
        list.add("刘德华");
        list.add("陈贤哲");
        list.add("风湿骨");

        ArrayList<String> list1 = new ArrayList<>();
        list1.add("杨幂");
        list1.add("张三丰");
        list1.add("王八");
        list1.add("杨紫");
        list1.add("陈贤哲");
        list1.add("风湿骨");
        Stream<String> limit = list.stream().filter(name -> name.length() == 3).limit(2);
        Stream<String> skip = list1.stream().filter(name -> name.startsWith("杨")).skip(1);
        Stream.concat(limit,skip).forEach(name -> {
            Actor actor = new Actor(name);
            System.out.println(actor);
        });
    }
}

class Actor {
    private String name;

    public Actor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Actor{" +
                "name='" + name + '\'' +
                '}';
    }

    public Actor() {
    }
}
