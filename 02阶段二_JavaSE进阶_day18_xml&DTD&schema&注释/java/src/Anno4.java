import java.lang.annotation.*;
// ElementType.FIELD : 成员变量可以注解
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD}) //  ElementType.TYPE : 类可以注解  ElementType.METHOD： 方法可以注解
@Retention(RetentionPolicy.RUNTIME) // 注解的生命周期，编译成字节码文件依然存在
@Inherited // 注解是否能继承  【类】
public @interface Anno4 {
}
