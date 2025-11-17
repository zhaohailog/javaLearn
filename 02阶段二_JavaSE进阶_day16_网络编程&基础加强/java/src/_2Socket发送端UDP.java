import java.io.IOException;
import java.net.*;

public class _2Socket发送端UDP {
    // UDP协议：面相无连接，最大64kb,快，不安全，数据丢失
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket(); // 1.找码头
        String message = "送给老丈人的礼物"; // 发送的数据
        byte[] buf = message.getBytes(); // 转成byte数组
        // 2.打包
        InetAddress address = InetAddress.getByName("127.0.0.1"); // 接收端地址
        int port = 10000; // 接收端端口
        DatagramPacket packet = new DatagramPacket(buf, buf.length,address,port);
        socket.send(packet); // 3.发送
        socket.close(); // 关闭，
    }
}
