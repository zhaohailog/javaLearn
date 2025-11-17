import java.util.Comparator;
import java.util.TreeMap;

public class TreeMap的小练习 {
    public static void main(String[] args) {
        /*
         * 需求： 利用TreeMap存储，键为学生，包含姓名和年龄属性，值为籍贯，按照年龄排序，如果年龄相同，则根据姓名进行
         * 排序
         *
         * */
        Student student = new Student("zhangsan", 18);
        Student student1 = new Student("lisi", 18);
        Student student2 = new Student("wangwu", 23);
        // 1.匿名内部类实现
        TreeMap<Student, String> map = new TreeMap<>(new Comparator<Student>() {

            @Override
            public int compare(Student o1, Student o2) {
                // 规则：年龄，再是姓名
                int result = o1.getAge() - o2.getAge();
                result = result == 0 ? o1.getName().compareTo(o2.getName()) : result;
                return result;
            }
        });
        // 2.Lambda表达式实现
        TreeMap<Student, String> map1 = new TreeMap<>((Student o1, Student o2) -> {
            int result = o1.getAge() - o2.getAge();
            result = result == 0 ? o1.getName().compareTo(o2.getName()) : result;
            return result;
        });
        map.put(student, "江苏");
        map.put(student1, "山东");
        map.put(student2, "云南");
        // 遍历打印(key和value要对应好类型)
        map.forEach((Student key, String value) -> {
            System.out.println(key + "=" + value);
        });
    }
}
