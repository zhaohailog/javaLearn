public enum Season {
    // 枚举项是一个对象。默认调用空参对象
    // 枚举本身就是一个类
    // 所有枚举类都是Enum类的子类

    SPRING("春"){
        @Override
        public void show() {
            System.out.println(this.name);
        }
    },
    SUMMER("夏"){
        @Override
        public void show() {
            System.out.println(this.name);
        }
    },
    AUTUMN("秋"){
        @Override
        public void show() {
            System.out.println(this.name);
        }
    },
    WINTER("冬"){
        @Override
        public void show() {
            System.out.println(this.name);
        }
    };  // 枚举： 枚举值直线，分割，最后的为；（如果后面没内容，可以不写；）
    public String name; // 成员变量
    // 枚举类的构造方法为 private
    private Season(String name) {
        this.name = name;
    }
    public abstract void show(); // 抽象方法,枚举项必须实现抽象方法
}
