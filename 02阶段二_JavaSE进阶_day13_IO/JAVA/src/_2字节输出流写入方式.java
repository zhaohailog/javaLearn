import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class _2字节输出流写入方式 {

    public static void main(String[] args) throws IOException {
        // 字节输出流写入方式：
        // 1.void write(byte b) : 码表中代表的
        // 2.void write(byte [] arr) : byte类型的数组
        // 3.void write(byte [] arr, int off, int len) : byte类型的数组 off开始位置 len长度
        FileOutputStream fileOutputStream = new FileOutputStream(System.getProperty("user.home")+"/Desktop/src");
        // 1
        byte b = 97;
        fileOutputStream.write(b);
        // 2
        byte[] bArr = {97,98,99};
        fileOutputStream.write(bArr);
        // 3
        byte[] bArrs = {97,98,99};
        fileOutputStream.write(bArrs,1,2);

        fileOutputStream.close(); // 释放资源
    }
}
