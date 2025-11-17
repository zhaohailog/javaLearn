import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class _14对象操作流多个对象 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

//        method1();
        // 对象操作输出流
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("a.txt"));
        // 方式2: 放在一个容器中
        ArrayList<Student> students = new ArrayList<Student>(List.of(new Student("zhangsan", 21), new Student("李四", 22), new Student("王五", 15)));
        objectOutputStream.writeObject(students);
        objectOutputStream.close();

        // 对象操作输入流
        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("a.txt"));
        ArrayList<Student> students2 = (ArrayList<Student>) objectInputStream.readObject(); // 强转
        // 循环遍历获取容器中的对象
        for (Student student : students2) {
            System.out.println(student);
        }
        objectInputStream.close();


    }

    // 第一种方式
    public static void method1() throws IOException {
        // 对象操作输出流
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("a.txt"));
        // 方式1
        objectOutputStream.writeObject(new Student("张三", 21));
        objectOutputStream.writeObject(new Student("李四", 22));
        objectOutputStream.writeObject(new Student("王五", 15));
        objectOutputStream.close();

        // 对象操作输入流
        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("a.txt"));
        while (true) {
            // 防止崩溃
            try {
                Student student = (Student) objectInputStream.readObject();
                System.out.println(student);
            } catch (EOFException | ClassNotFoundException e) {
                // 跳出
                System.out.println("跳出来了么");
                break;
            }
        }
        objectInputStream.close();

    }
}

class Student implements Serializable {
    public static final long serialVersionUID = 1L;
    private String name;
    private int age;

    public Student() {
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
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

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}