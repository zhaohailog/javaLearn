public class _7线程睡眠 {
    public static void main(String[] args) throws InterruptedException {
        // public static void sleep(long time) : 让线程睡眠一段时间，单位毫秒
//        System.out.println("睡觉前");
//        Thread.sleep(3000);
//        System.out.println("睡醒了");

        MyRunnable1 myRunnable1 = new MyRunnable1();
        Thread t1 = new Thread(myRunnable1);
        t1.start();
    }
}

// 自己创建的线程中睡眠
class MyRunnable1 implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            // 如果说，实现的抽象方法没有抛出，只能try/catch
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + ":" + i);
        }
    }
}
