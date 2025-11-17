import java.io.File;
import java.util.HashMap;

public class _8File小练习3 {
    public static void main(String[] args) {
        // 需求：统计桌面src文件夹中各种格式文件的个数
        // 思路：使用双列集合保存，键为类型，值为次数
        File file = new File(System.getProperty("user.home") + "/Desktop/src");
        System.out.println(file.exists());
        HashMap<String, Integer> map = new HashMap();
        getTypeCount(map, file);
        System.out.println(map);

    }

    public static void getTypeCount(HashMap map, File file) {
        File[] files = file.listFiles();
        for (File file1 : files) {
            // 判断是否为文件类型
            if (file1.isFile()) {
                String name = file1.getName(); // 获取文件名称，包括文件类型
                String[] split = name.split("\\."); // 通过\\.切割获取后缀
                if (split.length == 2) {
                    String key = split[1];
                    Object o = map.get(key); // 通过get获取对应的值
                    if (o == null) {
                        map.put(key, 1); // 如果值空，说明没有，put,设置值为1
                    } else {
                        Integer count = (Integer) o; // 存在值，获取对应的值再+1
                        map.put(key, ++count); // 重新保存
                    }
                }
            } else {
                getTypeCount(map, file1); // 如果是文件夹，进行递归，直到找到文件类型
            }
        }
    }
}
