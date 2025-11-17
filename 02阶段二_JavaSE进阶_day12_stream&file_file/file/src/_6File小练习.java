import java.io.File;
import java.io.IOException;

public class _6File小练习 {
    public static void main(String[] args) throws IOException {
        // 需求： 当前模块下的aaa文件夹下面创建a.tex文件

        File file = new File("./aaa");
        // 判断是否存在文件夹
        if (!file.exists()) {
            // 不存在，就创建这个文件夹
            file.mkdirs();
        }
        // 创建File对象
        File file1 = new File("./aaa/a.txt");
        // 判断是否存在文件
        if (!file1.exists()) {
            // 不存在就创建
            boolean newFile = file1.createNewFile();
            System.out.println(newFile);
        }
    }
}
