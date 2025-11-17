import java.math.BigDecimal;
import java.util.Objects;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {

        /*
        *  API(Application Programming Interface) 应用程序接口
        *  Math、 System、 Object、 Objects、 Arrays 【java提供的一些类，提供了方便的方法】
        * */

        // 1.Math【静态方法，构建方法为private】常用静态方法
        // 1.1 ceil: 向上取值
        System.out.println(Math.ceil(10.1));
        // 1.2 floor: 向下取值
        System.out.println(Math.floor(10.1));
        // 1.3 round: 四舍五入
        System.out.println(Math.round(5.3));
        // 1.4 max: 两数去大
        System.out.println(Math.max(1,2));
        // 1.5 min: 两数取小
        System.out.println(Math.min(1,2));
        // 1.6 random: 0.0-1.0取随机数
        System.out.println(Math.random());
        // 1.7 pow: a的b次方
        System.out.println(Math.pow(2,3));
        // 1.9 abs: 绝对值
        System.out.println(Math.abs(-10));

        // 2.System 【静态方法，构造方法为private】
        // 2.1 exit: 退出当前运行的java虚拟机。非0异常
        System.exit(0);
        // 2.2 currentTimeMillis: 获取当前时间(毫秒)，时间戳
        long start = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            System.out.println(i);
        }
        long end = System.currentTimeMillis();
        System.out.println(end - start); // 循环耗时
        // 2.3 arraycopy: 数组的拷贝
        int[] arr = {1,2,3,4,5};
        int[] copyArr = new int[10];
         // 将arr中的后两个拷贝到copyArr的后两个位置上
        System.arraycopy(arr,arr.length-2,copyArr,copyArr.length-2,2);
        System.out.println(copyArr);

        // 3.Object
        // Object是所有类的直接间接的父类
        // 3.1打印一个对象，就是打印Object的toSting()的返回值
        //    如果说不想打印地址值，就重写toString()方法
        Student student = new Student("张三",10);
        Student student1 = new Student("张三",10);

        System.out.println(student);
        System.out.println(student.toString());
        // 3.2 equals: 对比两个对象的地址值是否相同。如果想对比数据，可以重写 自动生成
        System.out.println(student == student1);
        System.out.println(student.equals(student1));

        // 经典面试题
        String s = "123";
        StringBuilder stringBuilder = new StringBuilder("123");
        // 字符串对equals方法进行了重写，要求传输的参数必须是字符串类型，否则返回false
        System.out.println(s.equals(stringBuilder)); // false
        // StringBuilder没有重写equals方法，用的是父类的，是对比地址值
        System.out.println(stringBuilder.equals(s)); // false

        // 4.Objects
        // 4.1 toString(对象): 返回对象的字符串内容
        System.out.println(Objects.toString(student));
        // 4.2 toStirng(对象，空默认值字符串)： 如果对象不为空，返回对象的字符串内容，否则返回默认字符串
        Student s2 = null;
        System.out.println(Objects.toString(s2,"我空了"));
        // 4.3 isNull: 判断对象是否为空
        System.out.println(Objects.isNull(s2)); // true
        // 4.4 nonNull: 潘丹对象是否为空（isNull的对立）
        System.out.println(Objects.nonNull(s2)); // false

        // 5.BigDecimal 【用来精准运算的类。+-x/ 实例化的时候传字符串和基本类型 一般传字符串】
        // 5.1 add: 加
        BigDecimal bigDecimal1 = new BigDecimal("0.1");
        BigDecimal bigDecimal2 = new BigDecimal("0.2");
        BigDecimal add = bigDecimal1.add(bigDecimal2);
        System.out.println(add);
        // 5.2 subtract: 减
        BigDecimal subtract = bigDecimal1.subtract(bigDecimal2);
        System.out.println(subtract);
        // 5.3 multiply: 乘
        BigDecimal multiply = bigDecimal1.multiply(bigDecimal2);
        System.out.println(multiply);
        // 5.4 divide: 除 【存在精度问题，一般要用三个参数】
        // 参数一： bigdecimal对象
        // 参数二： 保留位数
        // 参数三： 保留方式 常用的（进一法、去尾法、四舍五入）
        BigDecimal bigDecimal = new BigDecimal("10.0");
        BigDecimal bigDecimal3 = new BigDecimal("3.0");
        // 四舍五入 ROUND_HALF_UP
        // 进一法  BigDecimal.ROUND_UP
        // 去尾法  ROUND_FLOOR
        BigDecimal divide = bigDecimal.divide(bigDecimal3, 2, BigDecimal.ROUND_HALF_UP); // 四舍五入
        BigDecimal divide1 = bigDecimal.divide(bigDecimal3, 2, BigDecimal.ROUND_UP); // 进一法
        BigDecimal divide2 = bigDecimal.divide(divide1, 2, BigDecimal.ROUND_FLOOR); // 去尾法

    }
}