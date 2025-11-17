import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class _4类加载器加载本地文件 {
    public static void main(String[] args) throws IOException {
        // 获取类加载器对象
        ClassLoader classLoader = ClassLoader.getSystemClassLoader();
        // 获取字节流（文件要在src文件夹之下）
        InputStream resourceAsStream = classLoader.getResourceAsStream("prop.properties");
        // Properties对象
        Properties properties = new Properties();
        properties.load(resourceAsStream); // 加载本地文件
        System.out.println(properties);
        resourceAsStream.close(); // 关闭资源
    }
}
