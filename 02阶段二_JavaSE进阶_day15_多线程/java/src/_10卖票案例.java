public class _10卖票案例 {
    public static void main(String[] args) {
        Ticket ticket = new Ticket();

        Thread thread1 = new Thread(ticket);
        Thread thread2 = new Thread(ticket);
        Thread thread3 = new Thread(ticket);

        thread1.setName("窗口1");
        thread2.setName("窗口2");
        thread3.setName("窗口3");

        thread1.start();
        thread2.start();
        thread3.start();
    }
}

class Ticket implements Runnable {
    private int ticketNumber = 100;
    private Object object = new Object();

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
