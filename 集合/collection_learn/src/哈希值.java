import java.util.Objects;

public class 哈希值 {
    public static void main(String[] args) {

        // 哈希值：
        // 1.Object类中有个方法hashCode，来获取对象的哈希值
        // 2.哈希值是根据对象的地址或者属性值来计算获取的，是个int类型的数值
        // 3.如果没有重写类的hashCode方法，根据地址否则根据属性值

        Zhl zhl = new Zhl("zhangsan",23);
        Zhl zhl1 = new Zhl("lisi",25);

        System.out.println(zhl.hashCode());
        System.out.println(zhl.hashCode());
        System.out.println(zhl1.hashCode());


    }
}

class Zhl {
    private String name;
    private int age;

    public Zhl() {
    }

    public Zhl(String name, int age) {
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

    @Override
    public String toString() {
        return "Zhl{" +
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
        Zhl zhl = (Zhl) o;
        return age == zhl.age && Objects.equals(name, zhl.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
