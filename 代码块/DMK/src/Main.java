//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
// 代码块： 在java中，{}
public class Main {
    public static void main(String[] args) {


///////////////////  ------  局部代码块 -------- /////////////////
        /*
         *  位置： 方法内
         *  作用： 变量及时释放，提高内存利用率
         *
         * */
        {
            int a = 10;
            System.out.println(a);
        }

//        System.out.println(a);

        Student student = new Student();
        Student student1 = new Student(10);

        Person person = new Person();
        Person person1 = new Person(10);
    }
}

/*
*  构造代码块
*  位置： 类中方法外
*  特点： 每次构造方法的执行之前都会执行
*  作用： 多种构造方法的相同逻辑，可以放在狗仔代码块中执行，提高复用率
*
* */

class Student {
    {
        System.out.println("构造代码块中重复的内容");
    }

    public Student() {
        System.out.println("无参构造方法");
    }

    public Student(int a) {
        System.out.println("有参构造方法");
    }
}

/*
*  静态代码块
*  位置： 类中方法外
*  特点： 随着类的加载而加载，只执行一次，用static修饰
*  作用： 初始化特定的数据，一次
*
* */

class Person {
    static {
        System.out.println("静态代码块");
    }

    public Person() {
        System.out.println("无参");
    }

    public Person(int a) {
        System.out.println("有参");
    }
}


