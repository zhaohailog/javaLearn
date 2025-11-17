import java.util.Set;
import java.util.TreeSet;

public class Set存储自定义对象的使用 {
    public static void main(String[] args) {
        // 不带参，元素对应的对象要实现接口，重写接口的compareTo方法
        Set<Student4> set = new TreeSet<>();
        Student4 s1 = new Student4(20,"zhangsan");
        Student4 s2 = new Student4(21,"lisi");
        Student4 s3 = new Student4(22,"wangwu");
        Student4 s4 = new Student4(22,"zhaoliu");

        set.add(s1);
        set.add(s3);
        set.add(s2);
        set.add(s4);
        System.out.println(set);

        // 带参，参数通过匿名内部类重写copare方法 ds_mine_quth_zhang.png
//        TreeSet<Student1> student1s = new TreeSet<>(new Comparator<Student1>() {
//
//            @Override
//            public int compare(Student1 o1, Student1 o2) {
//                // o1: 当前要比较的对象
//                // 02: 上一个存储的对象
//                int result = o1.getAge() - o2.getAge();
//                result = result != 0 ? result : o1.getName().compareTo(o2.getName());
//                return result;
//            }
//        });
        // 带参数，通过Lambda表达式重写接口方法
        TreeSet<Student4> student1s = new TreeSet<>(((o1, o2) -> {
            int result = o1.getAge() - o2.getAge();
                result = result != 0 ? result : o1.getName().compareTo(o2.getName());
                return result;
        }));
        student1s.add(s1);
        student1s.add(s3);
        student1s.add(s2);
        student1s.add(s4);
        System.out.println(student1s);

    }
}

class Student4 implements Comparable<Student4> {
    private int age;
    private String name;

    public Student4() {
    }

    public Student4(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student4{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
    // Comparable接口方法重写
    // 返回值：
    // 负数：当前要存的元素放在左侧
    // 正数：当前要存的元素放在右侧
    // 0 : 相同，不存【当成重复元素】
    @Override
    public int compareTo(Student4 o) {
        // 需求： 如果年龄相同，比较姓名，只有都为0，才表示两个学生相同不录入
        int result = this.age - o.age;
        result = result == 0 ? this.name.compareTo(o.name) : result;
        return result;
    }
}
