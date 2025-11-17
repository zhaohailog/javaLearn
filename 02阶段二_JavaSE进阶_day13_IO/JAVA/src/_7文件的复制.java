import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class _7文件的复制 {
    public static void main(String[] args) throws IOException {
        // 需求： 将桌面上的文件，复制到模块下面
        // 文件输入流，读取数据
        FileInputStream fis = new FileInputStream(System.getProperty("user.home")+"/Desktop/道合appleid.txt");
        // 文件输出流，写入数据
        FileOutputStream fos = new FileOutputStream("./道合appleid.txt");
        int i;
        while ((i = fis.read()) != -1){ // 读出有效数据，再写入到指定的File
            fos.write(i);
        }
        // 释放资源
        fis.close();
        fos.close();
    }
}
