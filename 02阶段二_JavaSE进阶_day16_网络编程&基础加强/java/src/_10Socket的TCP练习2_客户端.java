import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.UUID;
import java.util.concurrent.*;
import java.util.logging.SocketHandler;

public class _10Socket的TCP练习2_客户端 {
    public static void main(String[] args) throws IOException {
        /*
         *  需求：
         *  客户端读取本地文件，并将这个文件通过网络传输到服务端，服务端将数据读取，保存到服务端本地；
         *
         * */

        // 客户端
        Socket socket = new Socket("127.0.0.1", 10006); // IP 端口号

        // 读取本地文件
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("./C/1.png"));

        // 通过Socket传输
        BufferedOutputStream bos = new BufferedOutputStream(socket.getOutputStream());
        int b;
        while ((b = bis.read()) != -1) { // 读
            bos.write(b); // 写
        }
        socket.shutdownOutput(); // 断

        // 获取服务端传来的反馈信息
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String str;
        while ((str = br.readLine()) != null) {
            System.out.println(str);
        }

        // 资源释放
        bis.close();
        socket.close();

        // 关闭资源
        bis.close();
        socket.close();
    }
}

// 服务端，
class _10Socket的TCP练习2_服务端 {
    public static void main(String[] args) throws IOException {
        // 获取服务端Socket
        ServerSocket serverSocket = new ServerSocket(10006);
        // 保证多次接收客户端，要放在训话中，不断
        // 这种多线程方式导致资源浪费，要用线程池
        /*
        * */
        // 线程池（7个参数，各个参数的含义，必须记住）
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                3, // 核心线程池数量
                10, // 线程池数量
                60, // 超时时间
                TimeUnit.SECONDS, // 时间单位
                new LinkedBlockingQueue<>(), // 任务队列
                Executors.defaultThreadFactory(), // 线程工厂
                new ThreadPoolExecutor.AbortPolicy() // 决绝策略

        );
        while (true) {
            Socket socket = serverSocket.accept(); // 等待客户端连接
            MyThread thread = new MyThread(socket);
            threadPoolExecutor.submit(thread); // 线程池提交

        }

//        bis.close();
//        socket.close();
//        serverSocket.close();

    }




}

class MyThread implements Runnable {
    private Socket socket;

    public MyThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        // 如果同时多个客户端连接，也要同时处理，要开启多线程
        // 开启多线程

            // 获取网络输入字节流
            BufferedInputStream bis = null;
            BufferedOutputStream bos = null;
            // 服务端反馈信息到客户端，用缓冲字符流
            BufferedWriter bw = null;
            try {
                bis = new BufferedInputStream(socket.getInputStream());
                // 获取本地缓冲写入字节流  使用的名称要唯一随机
                bos = new BufferedOutputStream(new FileOutputStream("./S/" + UUID.randomUUID().toString() + ".png"));
                int b;
                while ((b = bis.read()) != -1) {// 读，客户端传来的数据
                    bos.write(b); // 写，写入服务端本地
                }
                bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
                bw.write("文件接收到了");
                bw.newLine();
                bw.flush();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                if (bis != null) {
                    try {
                        bis.close();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                if (bos != null) {
                    try {
                        bos.close();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }


    }
}
