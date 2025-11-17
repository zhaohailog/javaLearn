import java.util.concurrent.locks.ReentrantLock;

public class _13Lock锁 {
    public static void main(String[] args) {
        Runnable3 runnable3 = new Runnable3();
        Thread thread1 = new Thread(runnable3);
        Thread thread2 = new Thread(runnable3);
        Thread thread3 = new Thread(runnable3);
        thread1.setName("窗口1");
        thread2.setName("窗口2");
        thread3.setName("窗口3");
        thread1.start();
        thread2.start();
        thread3.start();
    }
}

class Runnable3 implements Runnable {
    private int ticketCount = 100;
    // Lock类，是抽象类，要用实现类ReentrantLock
    // Lock锁，可以正常的添加锁和释放锁相对于同步锁来说，更加明确上锁和释放锁的步骤
    private ReentrantLock lock = new ReentrantLock();
    @Override
    public void run() {
        while (true) {
            // 注意锁的位置
            try {
                lock.lock();
                if (ticketCount > 0) {
                    Thread.sleep(10);
                    ticketCount--;
                    System.out.println(Thread.currentThread().getName() + "正在卖票" + ticketCount);
                } else {
                    System.out.println("票卖完了"); // 卖完之后，线程释放，导致所有的线程都能进入
                    break;
                }


            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock(); // 释放锁，放在finally方法中，防止异常阻断
            }
        }
    }
}
