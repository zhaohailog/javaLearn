import java.io.File;

public class _4File获取和判断 {
    public static void main(String[] args) {
        // 判断：
        File file = new File(System.getProperty("user.home")+"/Desktop");
        boolean file1 = file.isFile(); // 判断是否为文件
        boolean directory = file.isDirectory(); // 判断是否为目录
        boolean exists = file.exists(); // 判断是否存在
        System.out.println(file1);
        System.out.println(directory);
        System.out.println(exists);

        // 获取
        // 获取名称，文件的包括文件名和后缀名。如果是目录，则是目录名
        String name = file.getName();
        System.out.println(name);
    }
}
