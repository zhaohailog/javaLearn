import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.spi.LoggerFactoryBinder;

import java.util.Scanner;

public class _11日志LogBack {
    // 创建日志对象
    private static final Logger logger = LoggerFactory.getLogger("_11日志LogBack.class");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("输入姓名：");
        String name = scanner.nextLine();
        logger.info("姓名是：" + name);
        String age = scanner.nextLine();
        try {
            int intAge = Integer.parseInt(age);
            logger.info("输入了正确年龄{}", intAge);
        } catch (Exception e) {
           e.printStackTrace();
           logger.info("输入了错误的年龄");
        }

    }
}
