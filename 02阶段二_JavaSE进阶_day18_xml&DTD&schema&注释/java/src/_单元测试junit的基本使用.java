import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class _单元测试junit的基本使用 {
    public static void main(String[] args) {

    }
    // 单元测试
    // 方法要求： 非静态（static）、无返回值
    // 单元测试可以动态测试指定要求的方法。简约
    @Test  // 利用junit注解标记
    public void add() {
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println(sum);
    }

    @Before
    public void before() {
        System.out.println("before");
    }
    @After
    public void after() {
        System.out.println("after");
    }
}
