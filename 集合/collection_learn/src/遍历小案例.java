import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class 遍历小案例 {
    public static void main(String[] args) {
        // 需求： 创建三个学生对象，放在collection中，并迭代器遍历；
        Collection<Student> collection = new ArrayList();
        Student student = new Student("张三",20);
        collection.add(student);
        Student student1 = new Student("张四",21);
        collection.add(student1);
        Student student2 = new Student("张五",22);
        collection.add(student2);

        // 迭代器遍历
        Iterator<Student> iterator = collection.iterator();
        while (iterator.hasNext()) {
            Student student3 = iterator.next();
            System.out.println(student3);
        }
        System.out.println("---------------------------");
        // 增强for遍历
        for (Student student3 : collection) {
            System.out.println(student3);
        }
    }
}

class Student{
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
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
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
