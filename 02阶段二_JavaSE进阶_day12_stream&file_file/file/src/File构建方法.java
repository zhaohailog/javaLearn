import java.io.File;

public class File构建方法 {
    public static void main(String[] args) {
        // File: 告诉哪里操作文件目录和文件，包括删除和创建等
        // 构建方法1：根据路径进行
        String path = "C:\\Users\\Administrator\\Desktop\\";
        File file = new File(path);
        System.out.println(file);

        // 构建方法2：parent[String] child[String]
        String parent = "C:\\Users\\Administrator\\Desktop\\";
        String child = "a.txt";
        File file1 = new File(parent, child);
        System.out.println(file1);

        // 构建方法3： File child
        File file2 = new File("C:\\Users\\Administrator\\Desktop\\");
        String child1 = "a.txt";
        File file3 = new File(file2,child1);
        System.out.println(file3);
    }
}
