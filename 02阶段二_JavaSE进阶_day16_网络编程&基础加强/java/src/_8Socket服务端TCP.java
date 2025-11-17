import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.channels.SocketChannel;

public class _8Socket服务端TCP {
    public static void main(String[] args) throws IOException {
        // 1.创建服务器端的Socket
        ServerSocket serverSocket = new ServerSocket(10001);
        Socket accept = serverSocket.accept();// 等待客户端的连接。如果连接不到，就阻塞
        // 2.获得输入流，读数据
        InputStream inputStream = accept.getInputStream();
        int b;
        while ((b = inputStream.read()) != -1) {
            System.out.print((char) b);
        }
        // 3.释放资源
        inputStream.close();
        accept.close();
        serverSocket.close();
    }
}
