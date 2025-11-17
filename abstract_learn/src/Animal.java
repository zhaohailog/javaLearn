public abstract class Animal {
    public void drink(){
        System.out.println("喝水");
    }
    // 抽象方法： 没有方法体的方法。要在抽象类中实现
    // 抽象类： 里面可以定义抽象方法和成员方法，用abstract关键字进行标识
    public abstract void eat();
}
