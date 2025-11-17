import java.io.*;

public class _10字节缓冲流结合数组 {
    public static void main(String[] args) throws IOException {
        // 字节缓冲流结合数组

        // 字节缓冲输入流
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("./a.text"));

        // 字节缓冲输出流
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("./copy1.text"));

        // 自定义字节数组
        // 原理：内存中，缓冲输入流在写入到缓冲输出流的过冲不是一个字节一个字节的进行，而是通过字节数组规定的个数进行
        // 如此更加提高效率
        byte[] buf = new byte[1024];
        int len;
        while ((len = bis.read(buf)) != -1){
            bos.write(buf,0,len);
        }
        bis.close();
        bos.close();


        // 字节流：
        //      可以拷贝所有类型的文件

        // 字节缓冲流：
        //         借助字节流，创建缓冲区，提高拷贝的效率

        // 拷贝的方式：四种
        //          1.通过字节流，一个字节一个字节的进行read和write操作，效率低
        //          2.通过字节流，再根据字节数组进行read和write操作，效率相对高
        //          3.通过字节缓冲流，底层缓冲区为8129字节的缓冲区，进行读写，效率很高
        //          4.通过字节缓冲流，在底层缓冲区为8129字节数组的缓冲区之间的读写的基础上，再天机字节数组为过渡，进行读写，效率最高
    }
}
