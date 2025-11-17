import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class _9字符缓冲输入流特有功能 {
    public static void main(String[] args) throws IOException {
        // 字符缓冲输入流 BufferedReader readLine : 读入一整行数据
        // 相对于read 如果为空，返回null
        BufferedReader br = new BufferedReader(new FileReader("./a.txt"));
        String s; // readLine返回的是String, read返回值为int  readLine读到换行符后就到此为止 不会读取换行符但是
        while ((s = br.readLine()) != null){
            System.out.println(s);
        }
    }

}
