import java.lang.reflect.Field;

public class _6class对象获取Field对象 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException {
        Class<?> student = Class.forName("Student");
        // 所有公共Field对象
        Field[] fields = student.getFields();
        for (Field field : fields) {
            System.out.println(field.getName());
        }
        System.out.println("---------------");
        // 所有Field对象，包括私有的
        Field[] declaredFields = student.getDeclaredFields();
        for (Field field : declaredFields) {
            System.out.println(field);
        }
        System.out.println("---------------");
        // 公共Field对象，根据参数获取
        Field name = student.getField("money");
        System.out.println(name);
        System.out.println("---------------");
        // 私有Field对象
        Field name1 = student.getDeclaredField("name");
        System.out.println(name1);
    }
}
