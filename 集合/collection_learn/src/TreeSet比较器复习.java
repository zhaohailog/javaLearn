import java.util.Comparator;
import java.util.TreeSet;

public class TreeSet比较器复习 {
    public static void main(String[] args) {
        TreeSet<Person1> treeSet = new TreeSet<>(new Comparator<Person1>() {
            @Override
            public int compare(Person1 o1, Person1 o2) {
                // o1:当前比较的
                // o2:前一个
                int result = o1.age-o2.age; // 主要比较
                result = result == 0 ? o1.name.compareTo(o2.name) : result; // 次要比较
                return result;
            }
        });
        Person1 p1 = new Person1("zhangsan", 18);
        Person1 p2 = new Person1("lisi", 23);
        Person1 p3 = new Person1("wangwu", 22);
        Person1 p4 = new Person1("zhaoliu", 22);
        treeSet.add(p1);
        treeSet.add(p2);
        treeSet.add(p3);
        treeSet.add(p4);
        System.out.println(treeSet);
    }

}

class Person1 {
    public String name;
    public int age;

    public Person1() {
    }

    public Person1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person1{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
