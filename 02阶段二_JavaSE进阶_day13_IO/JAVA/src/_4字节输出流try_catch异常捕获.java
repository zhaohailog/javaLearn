import java.io.FileOutputStream;
import java.io.IOException;

public class _4字节输出流try_catch异常捕获 {

    public static void main(String[] args) {
        // 字节输出流的异常捕获：无论如何都要释放资源
        FileOutputStream fileOutputStream = null;
        try {
            System.out.println(2/0); // 这里异常，跳转到catch中。此时没有初始化字节输出流的对象
            fileOutputStream = new FileOutputStream("./a.txt");
            fileOutputStream.write(1);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                // 如果没有初始化字节输出流的话，必须非空判断
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
