import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class _7Socket客户端TCP {
    public static void main(String[] args) throws IOException {
        // 1.客户端创建Socket对象
        Socket socket = new Socket("127.0.0.1",10001);
        // 2.获得IO流，并写数据
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("abc".getBytes());
        // 3.释放资源
//        outputStream.flush();
        outputStream.close();
        socket.close();
    }
}
