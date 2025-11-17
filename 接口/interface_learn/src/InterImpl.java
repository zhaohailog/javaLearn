public class InterImpl implements Inter, InterA{
    @Override
    public void study() {
        System.out.println("学习");
    }

    @Override
    public void read() {
        System.out.println("两个接口中都有read实现，子类必须重写");
    }

    @Override
    public void print() {
        System.out.println("打印");
    }

    @Override
    public void print1() {
        System.out.println("打印1");
    }
}
