public class _2实现runnable的方式创建多线程 {
    public static void main(String[] args) {
        // 1.创建runnable类的对象
        MyRunnable myRunnable = new MyRunnable();
        // 2.创建Thread类对象
        Thread thread = new Thread(myRunnable);
        // 3.开启线程
        thread.start();


        // 1.创建runnable类的对象
        MyRunnable myRunnable1 = new MyRunnable();
        // 2.创建Thread类对象
        Thread thread1 = new Thread(myRunnable1);
        // 3.开启线程
        thread1.start();
    }
}

class MyRunnable implements Runnable {
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(Thread.currentThread().getName() + "---" + i);
        }
    }
}
