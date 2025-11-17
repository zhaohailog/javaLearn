import java.util.TreeSet;

public class TreeSet的比较器 {
    public static void main(String[] args) {

        Student5 student1 = new Student5("zhangsan", 16);
        Student5 student2 = new Student5("lisi", 13);
        Student5 student3 = new Student5("wangwu", 38);
        Student5 student4 = new Student5("zhaoliu", 48);
        Student5 student5 = new Student5("tianqi", 18);
        TreeSet<Student5> treeSet = new TreeSet<>();
        treeSet.add(student1);
        treeSet.add(student2);
        treeSet.add(student3);
        treeSet.add(student4);
        treeSet.add(student5);

        System.out.println(treeSet);

    }

}


class Student5 implements Comparable<Student5> {
    public String name;
    public int age;

    public Student5(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Student5() {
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
        return "Student4{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(Student5 o) {
        // o: 上一个
        int result = this.age - o.age;
        result = result == 0 ? this.name.compareTo(o.name) : result;

        return result;
    }
}
