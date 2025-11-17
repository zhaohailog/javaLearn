public class _5元注解 {
    public static void main(String[] args) throws ClassNotFoundException {
        Class<?> clazz = Class.forName("Zi");
        boolean annotationPresent = clazz.isAnnotationPresent(Anno4.class); // 判断类是否被注解，如果说字节码文件是子类，父类被注解（自定义注解能被元注解@Inherited修饰，为true）
        System.out.println(annotationPresent);
    }
}
@Anno4
class Fu {

}


class Zi extends Fu {

}

