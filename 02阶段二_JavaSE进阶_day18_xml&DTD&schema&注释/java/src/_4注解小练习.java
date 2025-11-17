import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class _4注解小练习 {
    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, InvocationTargetException {
        /*
        * 需求：
        *     判断指定类的成员方法中是否存在注解，并调用
        *
        *
        * */
        Class studentClass = Class.forName("AnnoTest"); // 获取AnnoTest类的字节码文件对象
        AnnoTest annoTest = (AnnoTest) studentClass.newInstance(); // 获取AnnoTest实例对象
        Method[] declaredMethods = studentClass.getDeclaredMethods(); // 获取AnnoTest的所有的方法对象
        for (Method declaredMethod : declaredMethods) { // 增强for遍历
            if (declaredMethod.isAnnotationPresent(Anno3.class)){ // 判断方法是否有指定的注解 参数：注解字节码文件对象
                declaredMethod.invoke(annoTest); // 方法对象调用方法 参数：类实例
            }
        }

    }
}


class AnnoTest {
    public void show() {
        System.out.println("AnnoTest -----show");
    }
    @Anno3
    public void method() {
        System.out.println("AnnoTest -----method");
    }
    @Anno3
    public void function() {
        System.out.println("AnnoTest -----function");
    }
}
