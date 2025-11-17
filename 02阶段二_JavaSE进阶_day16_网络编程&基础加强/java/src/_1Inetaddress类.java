import java.net.InetAddress;
import java.net.UnknownHostException;

public class _1Inetaddress类 {
    public static void main(String[] args) throws UnknownHostException {
//        System.out.println(InetAddress.get);
//        byte [] b = {(byte) 192,(byte)168,(byte)138,(byte)219};
        // 这个方法Mac上获取的有点区别
        InetAddress address = InetAddress.getByName("zhaohailongdeMacBook-Pro.local");
//        InetAddress localHost = InetAddress.getLocalHost();
        String hostAddress = address.getHostAddress();
        System.out.println("ip地址是：" + hostAddress);
        String hostName = address.getHostName();
        System.out.println("主机名是：" + hostName);

    }
}
