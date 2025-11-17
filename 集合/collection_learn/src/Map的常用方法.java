import java.util.HashMap;
import java.util.Map;

public class Map的常用方法 {
    public static void main(String[] args) {

        Map<String, String> map = new HashMap<>();

        map.put("heima001", "张三");
        map.put("heima002", "李四");
        map.put("heima003", "王五");
        // 7.isEmpty:是否为空
        boolean isEmpty = map.isEmpty();
        System.out.println(isEmpty);
        System.out.println(map);
    }

    // put
    public static void method1() {
        Map<String, String> map = new HashMap<>();
        // 1.put:添加键值对
        map.put("heima001", "张三");
        map.put("heima002", "李四");
        map.put("heima003", "王五");
        System.out.println(map);
    }

    // 2.containsKey:是否包含键,返回值是个bool，包含为true,否则为false
    public static void method2() {
        Map<String, String> map = new HashMap<>();

        map.put("heima001", "张三");
        map.put("heima002", "李四");
        map.put("heima003", "王五");

        //
        boolean isHasOne = map.containsKey("heima001");
        System.out.println(isHasOne);
        System.out.println(map);
    }

    // 3.containsValue: 是否包含值，返回是个bool,包含为true,否则为false
    public static void method3() {
        Map<String, String> map = new HashMap<>();

        map.put("heima001", "张三");
        map.put("heima002", "李四");
        map.put("heima003", "王五");
        boolean isHaveValue = map.containsValue("heima002");
        System.out.println(isHaveValue);
        System.out.println(map);
    }

    // 4.remove: 删除,返回删除的值
    public static void method4() {
        Map<String, String> map = new HashMap<>();

        map.put("heima001", "张三");
        map.put("heima002", "李四");
        map.put("heima003", "王五");

        String remove = map.remove("heima002");
        System.out.println(remove);
        System.out.println(map);
    }

    // 5. clear: 清空
    public static void method5() {
        Map<String, String> map = new HashMap<>();

        map.put("heima001", "张三");
        map.put("heima002", "李四");
        map.put("heima003", "王五");

        map.clear();
        System.out.println(map);
    }

    // 6.size:双列map的大小
    public static void method6() {

        Map<String, String> map = new HashMap<>();

        map.put("heima001", "张三");
        map.put("heima002", "李四");
        map.put("heima003", "王五");

        int size = map.size();
        System.out.println(size);
        System.out.println(map);
    }


    // 7.isEmpty:是否为空
    public static void method7() {
        Map<String, String> map = new HashMap<>();

        map.put("heima001", "张三");
        map.put("heima002", "李四");
        map.put("heima003", "王五");

        boolean isEmpty = map.isEmpty();
        System.out.println(isEmpty);
        System.out.println(map);
    }
}
