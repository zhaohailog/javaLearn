import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class _1中文的编码和解码 {
    public static void main(String[] args) throws UnsupportedEncodingException {


        // 解码
        // 将字节数组，转换成汉字的过程
        byte [] bytes = {-23, -69, -111, -23, -87, -84, -25, -88, -117, -27, -70, -113, -27, -111, -104};
        String str = new String(bytes,"UTF-8"); // 默认使用UTF-8的方式 gbk的方式为2个字节一个汉字
        System.out.println(str);



    }
    // 编码
    public static void bm() {
        // 编码
        String str = "黑马程序员";
        // 转成bytes数组
        byte[] bytes = str.getBytes();
        // 转换成成码表中的数字,字符串显示（idea中，中文默认用的是Unicode码表，一个汉字三个字节，UTF-8编码格式）
        String string = Arrays.toString(bytes);
        System.out.println(string);
    }
}
