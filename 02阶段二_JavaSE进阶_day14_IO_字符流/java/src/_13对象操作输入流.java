import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class _13对象操作输入流 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // 对象操作输入流
        // 进行对象的反序列化
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("./a.txt"));
        User o = (User) ois.readObject();// 反序列化读取，强制转成User
        System.out.println(o);
        ois.close();
    }
}
