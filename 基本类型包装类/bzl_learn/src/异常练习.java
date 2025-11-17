import java.util.Scanner;

public class 异常练习 {
    public static void main(String[] args) {
        // 需求： 录入一个学生，包含名字和年龄信息，年龄要18到25岁之间。直到录入正确为止；
        Student student = new Student();
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入学生姓名：");
        String name = scanner.nextLine();
        student.setName(name);
        while (true) {
            try {
                System.out.println("请输入学生年龄：");
                String ageString = scanner.nextLine();
                int age = Integer.parseInt(ageString); // 可能出现异常 catch (NumberFormatException e) {
                student.setAge(age); // 可能出现异常 catch (RuntimeException e) {
                break;
            } catch (NumberFormatException e) {
                System.out.println("请输入整数！");
                continue;
            } catch (AgeOutOfBoundsException e) {
                System.out.println(e.getMessage());
                continue;
            }

        }
        System.out.println(student);

    }

}

class Student {
    private String name;
    private int age;

    public Student() {
    }

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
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
        if (age >= 18 && age <= 25) {
            this.age = age;
        } else {
            // 主动抛出异常
            throw new AgeOutOfBoundsException("年龄不符合要求");
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
