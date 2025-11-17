import java.io.File;
import java.io.IOException;

public class _2File创建文件_文件夹 {

    public static void main(String[] args) throws IOException {

        // File对象创建多级文件夹
        String path = System.getProperty("user.home");
        String path1 = path + "/Desktop/Fuck/aaa/bbb/aaa";
        File file = new File(path1);
        boolean mkdir = file.mkdirs();
        System.out.println(mkdir);


    }
    // File对象创建文件
    public static void createNewFile() throws IOException {
        String path1 = System.getProperty("user.home");
        String path2 = path1 + "/Desktop/zhao.txt";
        File file = new File(path2);
        // createNewFile : 创建文件，返回创建结果。无论怎样，创建的是文件。
        boolean newFile = file.createNewFile();
        System.out.println(newFile);
    }
    // File对象创建一级文件夹
    public static void createNewFile1() throws IOException {

        String path = System.getProperty("user.home");
        String path1 = path + "/Desktop/Fuck";
        File file = new File(path1);
        boolean mkdir = file.mkdir();
        System.out.println(mkdir);
    }



}
