import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Map的遍历 {
    public static void main(String[] args) {
        // Map的遍历，是通过keySet方法获取到map中的所有的键，然后根据get方法，通过键获取对应的值
        Map<String,String> map = new HashMap<>();
        map.put("one husband","one wife");
        map.put("two husband","two wife");
        map.put("threes husband","threes wife");
        map.put("four husband","four wife");
        map.put("five husband","five wife");

        Set<String> strings = map.keySet(); // 得到一个Set集合（乱序，map所有的键）
        for (String key : strings) {
            String value = map.get(key);
            System.out.println(key + ":" + value);
        }
    }
}
