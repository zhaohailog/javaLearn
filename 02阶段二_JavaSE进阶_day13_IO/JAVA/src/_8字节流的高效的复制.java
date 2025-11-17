import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class _8字节流的高效的复制 {
    public static void main(String[] args) throws IOException {
        // 字节输入流，读
        FileInputStream fis = new FileInputStream(System.getProperty("user.home")+"/Desktop/道合appleid.txt");
        // 字节输出流，写
        FileOutputStream fos = new FileOutputStream("./道合appleid.txt");
        // 字节数组
        byte[] bytes = new byte[1024];
        int length; // 有效读出长度
        while ((length = fis.read(bytes)) != -1){ // 读的时候，和单独读的时候，传入的变成了数据【空】，返回的变成了有效长度【数据】
            fos.write(bytes,0,length);
        }
        fis.close();
        fos.close();
    }
}
