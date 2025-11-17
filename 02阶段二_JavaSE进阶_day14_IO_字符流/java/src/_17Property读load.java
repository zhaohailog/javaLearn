import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class _17Property读load {
    public static void main(String[] args) throws IOException {
        // void load(Read reader) 读取本地文件中的键值对，放在集合中
        Properties prop = new Properties();
        FileReader reader = new FileReader("prop.properties");
        prop.load(reader);
        reader.close();
        System.out.println(prop);

    }
}
