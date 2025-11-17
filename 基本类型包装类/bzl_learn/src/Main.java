//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {

        /*
        *     8种基本数据类型都有对应的包装类
        *     好处：包装类能有更多的方法进行操作
        *
        *     基本数据类型           包装类
        *     byte                 Byte
        *     short                Short
        *     int                  Integer
        *     long                 Long
        *     double               Double
        *     float                Float
        *     char                 Character
        *     boolean              Boolean
        * */

        // 需求： 判断某个int类型的数据是否在int范围内？
        // -2的31次方 - 2的31次方-1
        // 但是这个数字很难记，可以用Int的包装类进行操作
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);

        // Integer对象的获取
        // 1.构造方法创建【过时】
        Integer i1 = new Integer(1);
        Integer i2 = new Integer("1");
        System.out.println(i1);
        System.out.println(i2);
        // 2.静态方法创建 【建议】
        Integer i = Integer.valueOf(2);
        System.out.println(i);
        Integer i3 = Integer.valueOf("2");
        System.out.println(i3);
        // 3.直接将基本数据类型赋值给引用数据类型
        Integer i4 = 5; // 自动装箱： jdk1.5特性。jdk底层自动将基本数据类型转换成对应的包装类类型
        i4 += 200; // 200 + i4(自动拆箱) i4 = i4 + 200（自动装箱）
        System.out.println(i4);
        Integer i5 = null;
        if (i5 != null) {
            i5 += 200; // 报错，对于包装类类型，要先非空判断
            System.out.println(i5);
        }

        // int 和 String 相互转换
        // String --> int
        // Integer的静态方法parseInt
        String s = "2";
        int i6 = Integer.parseInt(s);
        // int -> String
        // 方式一： + ""
        int i7 = 2;
        String s7 = i7 + "";
        System.out.println(s7);
        // 方式二： String的静态方法valueOf
        String s8 = String.valueOf(i7);
        System.out.println(s8);
    }
}