import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class _2类加载器常用方法 {
    public static void main(String[] args) throws IOException {
        // public static getSystemClassLoader() : 获取系统类加载器
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        System.out.println(systemClassLoader);
        // public InputStream getResourcesAsStream(String name) : 加载资源文件
        // name: 相对路径，在src文件夹之下
        // 返回值： 字节流
        InputStream resourceAsStream = systemClassLoader.getResourceAsStream("prop.properties");
        Properties properties = new Properties();
        properties.load(resourceAsStream);
        System.out.println(properties);

    }
}
