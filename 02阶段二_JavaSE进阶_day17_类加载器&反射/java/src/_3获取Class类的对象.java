public class _3获取Class类的对象 {
    public static void main(String[] args) throws ClassNotFoundException {
        // 三种方式创建的Class对象是唯一的

        // 1. Class.forName(String classname)
        Class student = Class.forName("Student");

        // 2.类名.class
        Class student1 = Student.class;

        // 3.对象.getClass()
        Student student2 = new Student();
        Class aClass = student2.getClass();

        System.out.println(student == student1); // true
        System.out.println(student1 == aClass); // true


    }
}

// 创建个标准的JavaBean类
class Student {
    private String name;
    public int money;

    public Student() {
        System.out.println("公共无参");
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("公共有参"+this.name+this.age);
    }

    private Student(int age) {
        this.age = age;
        System.out.println("私有："+this.age);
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

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public void setAge(int age) {
        this.age = age;
    }

    private int age;


    public void study() {
        System.out.println("学生在学习");
    }
    public void run(String command) {
        System.out.println("学生在跑步");
    }

    private void sleep(String command) {
        System.out.println("学生在睡觉");
    }

    public String function4(String name){
        System.out.println("方法function4调用了,参数为："+name);
        return name;
    }
}
