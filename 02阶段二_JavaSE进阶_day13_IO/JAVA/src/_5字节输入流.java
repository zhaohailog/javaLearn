import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class _5字节输入流 {
    public static void main(String[] args) throws IOException {
        // 字节输入流
        // 读取的是文件中的一个字符在码表中的代表的数字。如果要看具体的，强转char
        FileInputStream fis = new FileInputStream("./a.text");
        int read = fis.read(); // 读取数据
        System.out.println((char)read); // 强转char
        fis.close(); // 释放资源
    }
}
