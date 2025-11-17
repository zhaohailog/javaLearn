import java.io.File;
import java.io.IOException;

public class _7File小练习2 {
    public static void main(String[] args) throws IOException {
        // 需求： 删除桌面上的src文件夹和里面的内容
        // 思路：判断类型，递归删除
        File file = new File(System.getProperty("user.home") + "/Desktop/src");
        System.out.println(file);
        deleteDir(file);
    }
    public static void deleteDir(File file) throws IOException{
        // 获取文件夹下面所有的内容
        File[] files = file.listFiles();
        for (File file1 : files) {
            // 判断是否为文件夹，是的话递归再进入
            if (file1.isFile()) {
                file1.delete();
            }else{
                // 如果是文件，直接删除
               deleteDir(file1);
            }
        }
        // 再删除src
        file.delete();
    }
}
