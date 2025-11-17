import java.io.File;

public class _5File获取list {
    public static void main(String[] args) {
        // 注意：
        // 1.当调用者为不存在的，返回null
        // 2.当调用者为一个文件的时候，返回null
        // 3.当调用者为一个空文件夹的时候，返回0
        // 4.当调用者为一个文件夹的时候，返回所有的文件类型和文件夹类型的File的对象的数组
        // 5.当调用者为一个文件夹的时候，内部存在隐藏的内容的时候，同样在数组中返回
        File[] files = new File("./").listFiles(); // listFiles（）：包含进入的动作
        for (File file : files) {
            System.out.println(file);
        }
    }
}
