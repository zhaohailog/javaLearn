import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Map的entry遍历 {
    public static void main(String[] args) {
        // Map的Entry的方式遍历，获取到Entry对象为元素的Set集合
        Map<String,String> map = new HashMap<>();
        map.put("one husband","one wife");
        map.put("two husband","two wife");
        map.put("threes husband","threes wife");
        map.put("four husband","four wife");
        map.put("five husband","five wife");

        Set<Map.Entry<String, String>> entries = map.entrySet(); // 获取Entry对象为元素的Set集合，乱序可能
        for (Map.Entry<String, String> entry : entries) {
            String key = entry.getKey(); // 键
            String value = entry.getValue(); // 值
            System.out.println(key+"="+value);
        }
    }
}
