import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class _3Socket接收端UDP {
    // 先运行接收端，建立连接
    // 接收端如果收不到数据，就阻塞
    // 接收端数据解析的时候，要传入接收数据length
    public static void main(String[] args) throws IOException {
        // 1.寻找码头，根据发送端指定port的为参数
        DatagramSocket socket = new DatagramSocket(10000);
        byte[] buf = new byte[1024];
        // 2.接收箱子
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
        socket.receive(packet); // 数据接收
        int length = packet.getLength(); // 接收数据长度
        String received = new String(buf, 0, length); // byte[] 转 String
        System.out.println("接收数据是："+received);
        socket.close(); // 资源关闭
    }
}
