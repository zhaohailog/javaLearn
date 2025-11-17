public @interface Anno1 {
    // 基本数据类型
    public int a() default 0;
    // 引用类型（如果说没有设置默认值，在调用注解的时候，必须设置属性值）
    public String name() default "itHeima";
    // Class 字节码文件类型
    public Class clazz() default Anno2.class;
    // 注解类型
    public Anno2 anno() default @Anno2();
    // 枚举类型
    public Season season() default Season.SPRING;
    // 一维数组（int）
    public int[] intArr() default {1,2,3,4};
    // 一维数组（枚举）
    public Season[] seasonArr() default {Season.SPRING};
    // 特殊注解
    public String value();
}
