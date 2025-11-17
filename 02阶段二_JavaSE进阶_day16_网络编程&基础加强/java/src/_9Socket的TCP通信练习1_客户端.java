import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class _9Socket的TCP通信练习1_客户端 {
    public static void main(String[] args) throws IOException {
        // 需求：
        // 客户端：发送hello到服务端
        // 服务端：接收到客户端的信息打印，并再发送汉字到客户端，你谁啊？客户端收到后打印


        Socket socket = new Socket("127.0.0.1", 10005);
        // 输出流，发送数据
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("hello".getBytes());
        socket.shutdownOutput(); // 向服务端发送结束标记，保证服务端读数据的时候不会阻塞

        // 接收 服务端  反馈数据
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String s;
        while ((s = bufferedReader.readLine()) != null) {
            System.out.println("客户端接收服务端的反馈数据："+s);
        }

        // 资源释放
        bufferedReader.close();
        outputStream.close();
        socket.close();

    }
}

class _9Socket的TCP通信练习1_服务端 {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(10005);
        Socket socket = serverSocket.accept(); // 服务端等待连接
        // 输入流，读客户端发送的数据
        InputStream inputStream = socket.getInputStream();
        int b;
        while ((b = inputStream.read()) != -1) {
            System.out.print((char) b);
        }
        // 向客户端发送回应数据
        // 需要转换，因为字节流要转换为字符流，保证编码解码正常
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        bufferedWriter.write("你好啊");
        bufferedWriter.newLine();

        // 释放数据
        bufferedWriter.close();
        inputStream.close();
        socket.close();
        serverSocket.close();
    }
}
