import java.util.HashSet;
import java.util.Objects;

public class HashSet小需求 {
    public static void main(String[] args) {
        // 需求： 将学生对象存入到HashSet中，遍历，如果说成员变量对应相同，则不存入
        HashSet<HashStudent> set = new HashSet<>();

        HashStudent student1 = new HashStudent("xiaohei",23);
        HashStudent student2 = new HashStudent("xiaohei",23);
        HashStudent student3 = new HashStudent("xiaobai",22);
        set.add(student1);
        set.add(student2);
        set.add(student3);
        for (HashStudent student : set) {
            System.out.println(student);
        }

        // 结论：如果说在HashSet中存储实例对象，必须重写equals方法和hashCode方法。否则根据地址值计算哈希值



    }
}

class HashStudent {
    private String name;
    private int age;

    public HashStudent() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public HashStudent(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "HashStudent{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        HashStudent that = (HashStudent) o;
        return age == that.age && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(name);
        result = 31 * result + age;
        return result;
    }
}