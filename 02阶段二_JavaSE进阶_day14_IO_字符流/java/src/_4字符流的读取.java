import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class _4字符流的读取 {
    public static void main(String[] args) throws IOException {
        // 字符流的读取和字节流的差不多
        FileReader fr = new FileReader("./a.txt");
        // 单个字符读取
//        int a;
//        while ((a = fr.read()) != -1) {
//            System.out.print((char) a);
//        }

        // 多个字符的读取
        char[] buf = new char[1024];
        int len;
        while ((len = fr.read(buf)) != -1) {
            System.out.println(new String(buf, 0, len)); // 字符串转换
        }
        fr.close();
    }
}
