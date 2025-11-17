import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class _9method的调用 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {
        // 1.获取class字节码文件对象
        Class<?> student = Class.forName("Student");
        // 2.获取指定方法
        Method function4 = student.getMethod("function4", String.class);
        // 3.调用指定方法
        // 3.1获取指定实例
        Student o = (Student) student.newInstance();
        // 3.2调用方法
        // 参数： 调用对象 参数
        // 返回值：方法调用返回值，有就接收，没有就不接收
        String zhangsan = (String) function4.invoke(o, "zhangsan");
        System.out.println(zhangsan);

    }
}
