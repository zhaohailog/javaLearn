import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class _7字符缓冲输出流 {
    public static void main(String[] args) throws IOException {
        // 字符缓冲输出流
        BufferedWriter bw = new BufferedWriter(new FileWriter("./a.txt"));

        // 1.写入字符
        bw.write(98);
        bw.write("\n");

        // 2.写入char数组
        char [] chars = {97,98,99,100};
        bw.write(chars);
        bw.write("\n");

        // 3.写入char数组的前三位
        bw.write(chars,0,3);
        bw.write("\n");

        // 4.写入字符串
        String str = "黑马程序员";
        bw.write(str);
        bw.write("\n");

        // 5.写入字符串的前三个
        bw.write(str,0,3);

        bw.flush();
        bw.close();
    }
}
