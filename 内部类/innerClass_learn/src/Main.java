import java.util.Random;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        /*
         *  内部类：在类中定义的类
         *  1.成员内部类
         *  2.局部内部类
         * */
        // 内部类对象的初始化格式：
        // 外部类名.内部类名 对象名 = new 外部类名().new 内部类名()
        Outer.Inner inner = new Outer().new Inner();
        inner.show();

        /*
         成员内部类也是成员，可以用修饰符修饰
         private: 私有的内部类，不能外部访问，可以通过外部列的方法间接访问调用
         static:  静态成员内部类，直接通过 外部类名.内部类名.方法 调用对应的方法

        * */
        // private修饰的成员内部类
        privateOuter outer1 = new privateOuter();
        outer1.method();
        // static修饰的成员内部类
        staticOuter.Inner staticInner = new staticOuter.Inner(); // static修饰的内部类的创建
        staticInner.show();
        staticOuter.Inner.method(); // 调用static修饰的内部类的静态方法



        /*
         *  局部内部类：外部类的方法中。需要在方法中创建并使用。可以访问外部类的成员变量
         * */
        jOuter jOuter = new jOuter();
        jOuter.method();

        /*
         *  匿名内部类：一种特殊的局部内部类。
         *   特点： 将继承/实现，重写，对象创建三个步骤合成一步。
         *   在接收创建的匿名内部类对象的时候，利用的是多态的思想 [父类引用指向子类对象]
         * */

        Interface1 interface1 = new Interface1() {
            @Override
            public void method() {
                System.out.println("method");
            }

            @Override
            public void show() {
                System.out.println("show");
            }
        };

        interface1.method();
        interface1.show();

         /*
          匿名内部类的实际应用： 在一个函数的参数形式是接口或者抽象类的时候
       * */

        goSwimming(new Swimming() {
            @Override
            public void swim() {
                System.out.println("冬天到了，我们去浪起来吧~");
            }
        });

        // lambda方式实现(函数编程思想)
        goSwimming(() -> System.out.println("冬天到了，我们去做吧~"));

        // Lambda表达式
        useStringHandler((msg) -> System.out.println("Lambda表达式" + msg));

        //  Lambda表达式【无参，有返回值】 匿名内部列实现方式
        useRandomNumberHandler(new RandomNumberHandler() {
            @Override
            public int getNumber() {
                Random random = new Random();
                int number = random.nextInt(100) + 1;
                return number;
            }

        });
        // Lambda表达式【无参，有返回值】
        useRandomNumberHandler(() -> {
            Random random = new Random();
            int number = random.nextInt(100) + 1;
            return number;
        });

        // Lambda表达式【有参，有返回值】
        // 匿名内部类
        useCalculator(new Calculator() {
            @Override
            public int add(int a, int b) {
                return a + b;
            }
        });
        // Lambda实现
        useCalculator(( a,  b) -> a + b);
    }

    public static void goSwimming(Swimming swimming) {
        swimming.swim();
    }

    public static void useStringHandler(StringHandler stringHandler) {
        stringHandler.printMessage("打印信息");
    }

    public static void useRandomNumberHandler(RandomNumberHandler randomNumberHandler) {
       int number = randomNumberHandler.getNumber();
        System.out.println(number);
    }

    public static void useCalculator(Calculator calculator) {
      int result =   calculator.add(1,2);
        System.out.println(result);
    }


}
// Lambda表达式练习【有参，有返回值】
interface Calculator {
    int add(int a, int b);
}
// Lambda表达式练习【无参，有返回值】
interface RandomNumberHandler {
    int getNumber();
}
// Lambda表达式练习【有参，无返回值】
interface StringHandler {
    void printMessage(String message);
}

// 匿名内部类的实际应用
interface Swimming {
    void swim();
}

// 匿名内部类
interface Interface1 {
    void method();

    void show();
}

// 局部内部类
class jOuter {
    private int a = 10;

    public void method() {
        int b = 20;
        class Inner {
            public void show() {
                System.out.println(a);
                System.out.println(b);
                System.out.println("inner....show");
            }
        }
        Inner inner = new Inner();
        inner.show();
    }
}

// static修饰的成员内部类
class staticOuter {
    static class Inner {
        public void show() {
            System.out.println("Inner show");
        }

        public static void method() {
            System.out.println("Inner method");
        }
    }
}

// private修饰的成员内部类
class privateOuter {
    private class Inner {
        public void show() {
            System.out.println("Inner show");
        }
    }

    public void method() {
        Inner inner = new Inner();
        inner.show();
    }
}

class Outer {
    private int b = 20;

    class Inner {
        private int a = 10;

        public void show() {
            System.out.println("show --- inner" + b);
        }
    }
}