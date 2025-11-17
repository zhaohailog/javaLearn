public class _12枚举的常用方法 {
    public static void main(String[] args) {
        // String name() : 获取枚举项的名称
        String name = Season.SPRING.name();
        System.out.println(name);
        // int ordinal() : 获取枚举项的索引位置
        int ordinal = Season.SPRING.ordinal();
        System.out.println(ordinal);
        // int compareTo() : 获取枚举项的索引差值
        int i = Season.SPRING.compareTo(Season.SUMMER);
        System.out.println(i);
        // String toString() : 获取枚举项的字符串名称
        String string = Season.SPRING.toString();
        System.out.println(string);
        // static T valueOf(Class<T> o, String name) : 获取枚举类对应枚举项名称
        Season season = Enum.valueOf(Season.class, Season.SUMMER.toString());
        System.out.println(season);
        // T[] values() : 获取枚举的所有枚举项的数组
        Season[] values = Season.values();
        for (Season value : values) {
            System.out.println(value);
        }
    }
}
