import java.util.HashMap;
import java.util.Map;

public class Map的基本使用 {
    public static void main(String[] args) {
        // Map: 集合的一种，双列存储，是个接口。元素为键值对，键值对对象，Entry对象
        // 特点：一一对应。键不可重复

        // 多态实现
        Map<String,String> map = new HashMap<>();
        map.put("heima001","张三");
        map.put("heima002","李四");
        map.put("heima003","王五");
        System.out.println(map);

    }
}
