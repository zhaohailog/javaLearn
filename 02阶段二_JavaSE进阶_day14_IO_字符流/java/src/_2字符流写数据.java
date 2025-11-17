import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class _2字符流写数据 {
    public static void main(String[] args) throws IOException {
        // 字符流 = 字节流 + 编码表
        // 字符流的底层为字节流

        // 创建字节输出流 字符串的方式更加简单
        //FileWriter fw = new FileWriter(new File("./a.txt"));
        FileWriter fw = new FileWriter("./a.txt");
        // 写入数据
        // 1.字节
        //fw.write(97);

        //2.字符数组
        //fw.write(new char[]{97,98,99});

        //3.字符数组【长度】
        //fw.write(new char[]{97,98,99},0,2);

        //4.字符串
        //fw.write("黑马程序员");

        // 5.字符串【截取】
        fw.write("黑马程序猿",0,3);
        fw.close();

    }
}
