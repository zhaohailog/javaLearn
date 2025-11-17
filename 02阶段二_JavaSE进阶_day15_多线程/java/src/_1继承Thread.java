public class _1继承Thread {
    public static void main(String[] args) {
        // 多线程中存在随机性，交替。所以，每次的运行结果不一样
        MyThread myThread = new MyThread();
        MyThread myThread2 = new MyThread();
        myThread.start();
        myThread2.start();
    }
}


class MyThread extends Thread {
    public MyThread() {
    }
    // 名字，构造方法
    public MyThread(String name) {
        super(name);
    }

    @Override
    // 线程在开辟后，run方法中就开始执行。
    // 由JVM调用run方法
    public void run() {
        super.run();
        for (int i = 0; i < 10; i++) {
            // getName : 获取线程名字
            System.out.println(getName() + ":" + i);
        }
    }
}