import java.util.Properties;
import java.util.Set;

public class _16Properties特有的方法 {
    public static void main(String[] args) {
        // 1. Object setProperty(String key, String value) 设置键值对
        Properties prop = new Properties();
        prop.setProperty("山东","济南");
        prop.setProperty("江苏","南京");
        System.out.println(prop);

        // 2. String getProperty(String key)  根据键获取对应的值
        Object o = prop.get("江苏");
        System.out.println(o);

        // 3. Set<String> stringPropertyNames() 获取键集合
        Set<String> strings = prop.stringPropertyNames();
        for (String string : strings) {
            System.out.println(string + "=" + prop.getProperty(string));
        }
    }
}
