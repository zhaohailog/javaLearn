import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class _3字节流写数据换行拼接 {
    public static void main(String[] args) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream("./a.text",true); // append:是否在原有的基础上拼接。默认false
        fileOutputStream.write(97);
        fileOutputStream.write("\n".getBytes()); // 添加换行 windows: \n\r mac:\n linus: \r  转换的时候要换成byte类型
        fileOutputStream.write(98);
        fileOutputStream.write("\n".getBytes());
        fileOutputStream.write(99);
        fileOutputStream.write("\n".getBytes());
        fileOutputStream.write(100);
        fileOutputStream.write("\n".getBytes());
        fileOutputStream.close();
    }
}
