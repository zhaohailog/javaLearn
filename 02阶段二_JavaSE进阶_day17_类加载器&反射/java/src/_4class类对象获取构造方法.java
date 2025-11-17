import java.lang.reflect.Constructor;

public class _4class类对象获取构造方法 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException {
        Class<?> student = Class.forName("Student");
        // 获取类对象的所有的公共构造方法数组
        // Constructor<?>[] getConstructors()
        Constructor<?>[] constructors = student.getConstructors();
        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor);
        }
        // 获取类对象的所有的构造方法数组
        // Constructor<?>[] getDeclaredConstructors()
        Constructor<?>[] declaredConstructors = student.getDeclaredConstructors();
        for (Constructor<?> constructor : declaredConstructors) {
            System.out.println(constructor);
        }
        // 获取具体的公共构造方法
        // Constructor<T> getConstructor(Class<?> ...parameterTypes)
        Constructor<?> constructor = student.getConstructor(); // 空参
        System.out.println(constructor);
        Constructor<?> constructor1 = student.getConstructor(String.class, int.class); // String name,  int age
        System.out.println(constructor1);
        // 获取具体的构造方法
        // Constructor<T> getDeclaredConstructor(Class<?> ...parameterTypes)
        Constructor<?> constructor3 = student.getDeclaredConstructor(int.class); // int age
        System.out.println(constructor3);



    }
}
