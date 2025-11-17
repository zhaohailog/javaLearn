import java.io.FileWriter;
import java.io.IOException;

public class _3字符流的刷新和关闭 {
    public static void main(String[] args) throws IOException {
       // flush() : 刷新流，能够将数据写入文件中
       // close() : 关闭流，关闭之后资源已经释放，不能再写入数据，关闭资源之前，先刷新

        FileWriter fw = new FileWriter("./a.txt");
        fw.write("黑马程序猿");
        fw.flush(); // 刷新流
        fw.close();
//        fw.write("666"); // 关闭流之后，再写，就崩溃

    }
}
