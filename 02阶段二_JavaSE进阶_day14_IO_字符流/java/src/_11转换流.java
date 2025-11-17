import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;

public class _11转换流 {
    public static void main(String[] args) throws IOException {
        // JDK11开始，转换流可以不用了
        // 字符输入流，指定解码的解码表的类型为GBK，保证编码和解码统一，保证不出错。
        FileReader fileReader = new FileReader(System.getProperty("user.home")+"/Desktop/src", Charset.forName("GBK"));
    }
}
