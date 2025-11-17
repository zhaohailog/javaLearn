import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Scanner;

public class _4Socket练习 {
    public static void main(String[] args) throws IOException {
        // 需求：
        // 发送端：不断的发送数据，直到发送886，断开连接
        // 接收端：不断接收数据


        // 发送端：
        DatagramSocket socket = new DatagramSocket();
        while (true) {
            Scanner scanner = new Scanner(System.in);
            String data = scanner.nextLine();
            if ("886".equals(data)) {
                break;
            }
            byte[] buf = data.getBytes();
            int len = buf.length;
            InetAddress address = InetAddress.getByName("127.0.0.1");
            int port = 10000;
            DatagramPacket packet = new DatagramPacket(buf, len, address, port);
            socket.send(packet);
        }
        socket.close();
    }
}

class Recived {
    public static void main(String[] args) throws IOException {
        // 接收端
        DatagramSocket socket = new DatagramSocket(10000);
        while (true) {
            byte[] buf = new byte[1024];
            int len = buf.length;
            DatagramPacket packet = new DatagramPacket(buf, len);
            socket.receive(packet);
            String data = new String(buf, 0, packet.getLength());
            System.out.println(data);
        }
    }
}
