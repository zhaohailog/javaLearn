import java.lang.reflect.Method;

public class _8method获取 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException {
        Class<?> student = Class.forName("Student");
        Method[] methods = student.getMethods(); // 获取公共方法数组，包含继承
        for (Method method : methods) {
            System.out.println(method);
        }
        System.out.println("----------------------");
        Method[] declaredMethods = student.getDeclaredMethods(); // 获取所有方法数组，不包含继承的
        for (Method method : declaredMethods) {
            System.out.println(method);
        }
        System.out.println("----------------------");
        Method study = student.getMethod("study"); // 获取公共的某个方法 参数： 方法名字符串 ...参数类型字节码文件
        System.out.println(study);

        System.out.println("----------------------");
        Method sleep = student.getDeclaredMethod("sleep", String.class); // 获取所有的某个方法（不包括继承） 参数： 方法名字符串 ...参数类型字节码文件
        System.out.println(sleep);
    }
}
