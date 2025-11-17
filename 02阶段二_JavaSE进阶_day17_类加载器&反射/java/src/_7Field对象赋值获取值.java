import java.lang.reflect.Field;

public class _7Field对象赋值获取值 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, InstantiationException, IllegalAccessException {
        Class<?> student = Class.forName("Student");
        Field money = student.getField("money"); // 公共成员变量对象
        Object o = student.newInstance(); // 获取实例对象
        money.set(o,400); // 设置特定实例的成员变量的值

        Field name = student.getDeclaredField("name"); // 获取私有成员变量name的Field对象
        name.setAccessible(true); // 临时取消权限检测
        name.set(o,"wangwu"); // 设置特定实例的私有成员变量的值
        Object o1 = name.get(o); // 获取特定对象的成员变量的值

    }
}
