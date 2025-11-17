import java.io.IOException;
import java.net.*;

public class _5Socket组播 {
    public static void main(String[] args) throws IOException {
        // 发送端 组播
        DatagramSocket socket = new DatagramSocket();
        String sendMessage = "你好，组播";
        byte[] sendMessageByte = sendMessage.getBytes();
        InetAddress zbAddress = InetAddress.getByName("224.0.1.0"); // 组播地址
        DatagramPacket dp = new DatagramPacket(sendMessageByte,sendMessageByte.length,zbAddress,10000);
        socket.send(dp);
        socket.close();
    }
}

class ZBReceiver {
    public static void main(String[] args) throws IOException {
        // 接收端 组播
        MulticastSocket socket = new MulticastSocket(10000); // 组播的码头
        socket.joinGroup(InetAddress.getByName("224.0.1.0")); // 本机绑定组播地址
        DatagramPacket dp = new DatagramPacket(new byte[1024], 1024);
        socket.receive(dp);
        System.out.println(new String(dp.getData(),0,dp.getLength()));
        socket.close();
    }
}
