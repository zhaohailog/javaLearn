public class _11卖票案例_多Thread对象实现 {
    public static void main(String[] args) {
        Ticket1 ticket1 = new Ticket1();
        Ticket1 ticket2 = new Ticket1();
        ticket1.setName("窗口1");
        ticket2.setName("窗口2");
        ticket1.start();
        ticket2.start();


    }
}

class Ticket1 extends Thread {
    // 数据要共享
    // 锁要唯一
    // 结论：锁的对象和数据要唯一  -> 加static
    private static int ticketNumber = 100;
    private static Object object = new Object();

    @Override
    public void run() {
        while (true) {
            // 同步代码块  解决线程安全
            // 问题： 线程多的时候，导致资源的浪费
            synchronized (object) {
                if (ticketNumber == 0) {
                    // 票卖完了
                    break;
                } else {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    ticketNumber--;

                    System.out.println(Thread.currentThread().getName() + "正在卖票" + "还剩下：" + ticketNumber);
                }
            }
        }
    }
}