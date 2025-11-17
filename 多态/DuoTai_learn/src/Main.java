//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {

        // 多态是面向对象的三大特征之一
        /*
        *   多态的前提：
        *  1.要有继承/实现的关系
        *  2.要有重写
        *  3.要父类引用指向子类对象
        * */

        /*
        *  多态中成员的访问特点：
        *  1.成员变量：编译看左边（父类），运行看左边（父类） 【多态中，成员变量没有重写】
        *  2.成员方法：编译看左边（父类），运行看右边（子类）
        *
        * */

        /*
        *  多态的好处和缺点：
        *  1.好处： 提高程序的扩展性
        *  2.缺点： 对子类的特有成员的调用不能实现
        * */

        /*
        *  多态中的转型：
        *  *向上转型：父类引用指向子类对象
        *  *向下转型：父类引用转换子类对象
        * */


        /*
        *  多态类型转换的隐患：可能出现目标类型和实际类型不匹配的状况
        *  用instanceof进行类型判断
        * */

        Dog dog = new Dog();

        Animal animal = new Dog();
        System.out.println(animal.a);
        animal.eat();
        System.out.println("-----------------------------");

        useAnimal(new Dog());
        useAnimal(new Cat());
        System.out.println("-----------------------------");

        // 向下转型
        Animal animal2 = new Dog();
        Dog dog2 = (Dog) animal2;
        dog2.sleep();
    }

    public static void useAnimal(Animal animal) {
        animal.eat();
        // instanceof类型判断后，调用特有的成员
        if (animal instanceof Dog) {
            ((Dog) animal).sleep();
        }
    }
}

class Animal {
    int a = 10;
    public void eat() {
        System.out.println("动物吃饭");
    }
}
class Dog extends Animal {
    int a = 20;
    public void eat() {
        System.out.println("狗吃肉");
    }

    public void sleep() {
        System.out.println("我是狗的特有的方法");
    }
}

class Cat extends Animal {
    public void eat() {
        System.out.println("猫吃鱼");
    }
}