import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class _8字符缓冲输出流特有功能 {
    public static void main(String[] args) throws IOException {
        // 字符缓冲输出流 BufferedWriter 特有的方法 nextLine 换行
        // 等价于write("\n")
        BufferedWriter bw = new BufferedWriter(new FileWriter("./a.txt"));
        bw.write("黑马程雨欣");
        bw.newLine();
        bw.write("啊哈哈哈");
        bw.newLine();
        bw.write("kkkkkkkkkk");
        bw.flush();
        bw.close();
    }
}
