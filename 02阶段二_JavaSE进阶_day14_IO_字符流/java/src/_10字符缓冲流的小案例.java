import java.io.*;
import java.util.Arrays;

public class _10字符缓冲流的小案例 {
    // 需求： 读取文件中的数据，排序后，再写入文件中
    public static void main(String[] args) throws IOException {
        // 1.从本地文件中读取数据
        BufferedReader br = new BufferedReader(new FileReader("./a.txt"));
        String s = br.readLine();
        br.close();
        // 2.将数据按照空格切割，放在数组中
        String[] split = s.split(" ");
        // 3.将字符串数据遍历转换成Int类型，再存入数组中
        int []arr = new int[split.length];
        for (int i = 0; i < split.length; i++) {
            String temp = split[i];
            arr[i] = Integer.parseInt(temp);
        }
        // 4.排序
        Arrays.sort(arr);
        // 5.创建字符缓冲输出流，遍历写入数据（加上空格）
        BufferedWriter bw = new BufferedWriter(new FileWriter("./a.txt"));
        for (int i = 0; i < arr.length; i++) {
            bw.write(arr[i] + " ");
        }
        bw.close();
    }
}
