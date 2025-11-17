import java.io.FileInputStream;
import java.io.IOException;

public class _6字节输入流的多个读取 {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("./a.text");
        int b;
        // 字节输入流在循环读取的时候，如果读取不到内容，对应的字节为-1. 根据这个特点，可以很好的结束循环释放资源
        while ((b = fis.read()) != -1){
            System.out.print((char)b);

        }
        fis.close();
    }
}
