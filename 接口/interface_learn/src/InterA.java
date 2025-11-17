public interface InterA {
    public abstract void print();
    public abstract void print1();

    public default void print2(){
        System.out.println("print2");
    }

    public default void read(){
        System.out.println("readA");
    }
}
