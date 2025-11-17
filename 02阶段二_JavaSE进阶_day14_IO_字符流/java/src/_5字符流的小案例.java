import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class _5字符流的小案例 {
    public static void main(String[] args) throws IOException {
        // 需求： 录入用户名和密码，保存到本地文件中，要换行保存
        // 本地录入
        Scanner scanner = new Scanner(System.in);
        System.out.println("输入用户名");
        String username = scanner.next();
        System.out.println("输入用户密码");
        String password = scanner.next();
        // 字符输出流
        FileWriter fileWriter = new FileWriter("./a.txt");
        fileWriter.write(username);
        fileWriter.write("\n");
        fileWriter.write(password);
        fileWriter.close();
    }
}
