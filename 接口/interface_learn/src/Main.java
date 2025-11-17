//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {

        /*
        *  接口：
        *  概念：其中的方法全部为抽象方法；
        *  注意：1.不能被实例化 2.和类之间的关系是实现关系 3.类可以实现多个接口；
        *  作用：定义规则和扩展的；
        * */

        // 接口中的成员特点：
        // 1.成员变量默认 public static final修饰
        // 2.构造函数：没有
        // 3.成员函数： 抽象函数 默认 public abstact      实现函数，必须有default 默认public修饰
        //   如果多实现的接口有相同的实现的成员方法，必须重写。免得冲突

        InterImpl ii = new InterImpl();
        ii.study();
        ii.print();
        ii.print1();
        ii.print2();
        ii.read();

        // 接口静态方法
        Inter.learn();
    }
}