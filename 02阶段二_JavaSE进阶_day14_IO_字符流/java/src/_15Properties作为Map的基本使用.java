import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class _15Properties作为Map的基本使用 {
    public static void main(String[] args) {
        Properties prop = new Properties();
        // 增
        prop.put("勤奋","才有能力");
        prop.put("低调","才能成事");
        prop.put("德行","才有优雅");
        System.out.println(prop);
        // 删
        prop.remove("低调");
        System.out.println(prop);

        // 改(就是增，存在的，覆盖，就是改)
        prop.put("成熟的稻谷都是低着头的","只有那些干瘪的稻子，喜欢招摇");
        prop.put("德行","决定上限");
        System.out.println(prop);
        System.out.println("===================");
        // 查(两种方式)
        // 1.根据key
        Set<Object> objects = prop.keySet();
        for (Object object : objects) {
            String key = object.toString();
            String value = (String) prop.get(key);
            System.out.println(key + "=" + value);

        }
        System.out.println("===================");
        // 2.根据兼职对象
        Set<Map.Entry<Object, Object>> entries = prop.entrySet();
        for (Map.Entry<Object, Object> entry : entries) {
            System.out.println((String)entry.getKey() + "=" + (String)entry.getValue());
        }
    }
}
