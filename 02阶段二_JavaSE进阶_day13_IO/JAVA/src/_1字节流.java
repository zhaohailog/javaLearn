import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class _1字节流 {
    public static void main(String[] args) throws IOException {
        // 字节输出流,能创建对应文件，并写入数据
        FileOutputStream fileOutputStream = new FileOutputStream(System.getProperty("user.home") + "/Desktop/src/a.txt");
        fileOutputStream.write(97); // 写入数据
        fileOutputStream.close(); // 释放资源
    }
}
