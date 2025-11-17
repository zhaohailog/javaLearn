import java.io.IOException;
import java.net.*;

public class _6Socket广播 {
    public static void main(String[] args) throws IOException {
        // 广播  发送端
        DatagramSocket socket = new DatagramSocket();
        String sendMessage = "你好，广播";
        byte[] sendMessageByte = sendMessage.getBytes();
        int len = sendMessageByte.length;
        InetAddress address = InetAddress.getByName("255.255.255.255"); // 广播地址（和单播的唯一区别）
        int port = 10000;
        DatagramPacket packet = new DatagramPacket(sendMessageByte, sendMessageByte.length, address, port);
        socket.send(packet);
        socket.close();
    }
}

class GBReceied {
    public static void main(String[] args) throws IOException {
        // 广播 接收端(和单播的接收端一样)
        DatagramSocket socket = new DatagramSocket(10000);
        byte[] receiveMessageByte = new byte[1024];
        int len = receiveMessageByte.length;
        DatagramPacket packet = new DatagramPacket(receiveMessageByte, len);
        socket.receive(packet);
        String receiveMessage = new String(packet.getData(), 0, packet.getLength());
        System.out.println(receiveMessage);
        socket.close();
    }
}
