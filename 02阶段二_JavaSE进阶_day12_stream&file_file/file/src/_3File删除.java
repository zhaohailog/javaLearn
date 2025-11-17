import java.io.File;

public class _3File删除 {
    public static void main(String[] args) {
        // 删除
        // 注意点：
        // 1.删除后不在回收站，从硬盘层面删除
        // 2.删除的只能是文件或者是空文件夹。如果文件夹内有内容，删除失败

        String path = System.getProperty("user.home");
        String path1 = path + "/Desktop/Fuck";
        File file = new File(path1);
         // 删除
        boolean delete = file.delete();
        System.out.println(delete);
    }
}
