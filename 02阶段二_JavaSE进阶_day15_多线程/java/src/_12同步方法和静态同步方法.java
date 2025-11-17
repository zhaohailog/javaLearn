public class _12同步方法和静态同步方法 {
    public static void main(String[] args) {
        Runnable2 runnable = new Runnable2();
        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);
        thread1.setName("窗口1");
        thread2.setName("窗口2");
        thread1.start();
        thread2.start();

    }
}


class Runnable2 implements Runnable {

    private static int ticketCount = 100;

    @Override
    public void run() {
        while (true) {
            if ("窗口1".equals(Thread.currentThread().getName())) {
                // 同步方法
                // 同步对象：this
                boolean b = synchronizedMethod();
                if (b) {
                    break;
                }
            }
            if ("窗口2".equals(Thread.currentThread().getName())) {
                // 同步代码块
                // 同步对象可以自定义
                synchronized (this) {
                    if (ticketCount == 0) {
                        System.out.println("票卖完了");
                        break;
                    } else {
                        try {
                            Thread.sleep(10); // 睡10毫秒
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        ticketCount--;
                        System.out.println(Thread.currentThread().getName() + "正在卖票，还剩下" + ticketCount);
                    }
                }
            }
        }
    }
    // 同步方法: 在返回值前面添加synchronized，同步对象为this
    // 同步静态方法： 同步对象为-> 类名.class (字节码文件对象)
    public static synchronized boolean synchronizedMethod() {
        // 同步代码块
        if (ticketCount == 0) {
            System.out.println("票卖完了");
            return true;
        } else {
            try {
                Thread.sleep(10); // 睡10毫秒
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            ticketCount--;
            System.out.println(Thread.currentThread().getName() + "正在卖票，还剩下" + ticketCount);

            return false;
        }
    }
}
