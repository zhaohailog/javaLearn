import java.io.*;

public class _9字节缓冲流 {
    public static void main(String[] args) throws IOException {
        // 字节缓冲流：作用就是创建缓冲区，保证数据的读写更加快速
        // 字节缓冲输入流
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("./a.text"));
        // 字节缓冲输出流
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("./copy.text"));
        // 拷贝操作
        int c;
        while ((c = bis.read()) != -1){
            bos.write(c);
        }
        bis.close();
        bos.close();
    }
}
