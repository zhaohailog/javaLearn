import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;

public class _18Property的保存数据store {
    public static void main(String[] args) throws IOException {
        // void store(Writer writer, String comments) : 将键值对写入本地文件中 comments：注释
        Properties prop = new Properties();
        prop.setProperty("zhangsan","123456");
        prop.setProperty("ks","123456");
        FileWriter fw = new FileWriter("prop.properties");
        prop.store(fw,null);
        fw.close();
    }
}
