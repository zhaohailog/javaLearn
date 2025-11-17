public interface InterB {
    public abstract void print();
    default void read(){
        System.out.println("read_interB");
    }
}
