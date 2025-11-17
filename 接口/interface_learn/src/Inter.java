
// 接口和接口之间，继承且可多继承。父接口们存在默认方法如果重复，子接口必须重写（否则出现混乱）
public interface Inter extends InterA,InterB {
    public abstract void study(); // 默认 public abstract

    public static final int a = 10; // 默认 public static final

    // 接口中可以有实现的实力方法，必须用default修饰 默认public 实现类中如果实现了多个的接口，接口中又有相同的
    // default的实现的方法，那么必须实现。否则可以不实现
    public default void read() {
        System.out.println("read");
    }

    // 接口中可以定义静态方法，只能用接口.的方式调用。不能用实现类调用
    public static void learn() {
        System.out.println("learn");
    }


    default void write1() {
//        fuck();
    }

    public static void write2(){
//        fuck1();
    }

    // JDK9,接口中可以定义私有方法和私有静态方法(这里不行，因为java版本为8，不是9)
//    private  void fuck(){
//        System.out.println("fuck");
//    }
//    private static void fuck1(){
//        System.out.println("fuck1");
//    }
}
