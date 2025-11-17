package com.zhl.继承_方法重写注意事项;

public class 主 {
    public static void main(String[] args) {
        // 1.父类的私有方法无法重写
        // 2.父类的静态方法无法被重写（子类中可以定义方法名，参数列表，返回值类型相同的静态方法，但是和父类的五关）
        // 3.重写的方法的权限要大于等于父类的方法的权限

            子 z = new 子();
            z.show();
        
    }
}
