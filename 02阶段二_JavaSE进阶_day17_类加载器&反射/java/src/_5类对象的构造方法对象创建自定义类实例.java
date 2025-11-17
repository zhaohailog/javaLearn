import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class _5类对象的构造方法对象创建自定义类实例 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        // public T newInstance(Object... initArgs) : 反射创建实例
        // 公共无参
        Class<?> student = Class.forName("Student");
        Constructor<?> constructor = student.getConstructor();
        Student o = (Student) constructor.newInstance(); // 强转Student对象
        System.out.println(o);

        // 公共有参
        Constructor<?> constructor1 = student.getConstructor(String.class, int.class);
        Student o1 = (Student) constructor1.newInstance("zhangsan",23); // 强转Student对象
        System.out.println(o1);

        // 私有
        Constructor<?> constructor2 = student.getDeclaredConstructor(int.class);
        constructor2.setAccessible(true); // 临时取消访问权限检测 否则private的类型不能创建
        Student o2 = (Student) constructor2.newInstance(23); // 强转Student对象
        System.out.println(o2);
    }
}
