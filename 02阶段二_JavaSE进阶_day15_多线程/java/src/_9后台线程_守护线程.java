public class _9后台线程_守护线程 {
    public static void main(String[] args) {
        // 守护线程/后台线程： 当普通线程结束的时候，守护线程就没有进行下去
        // 的必要了，但是不不是会立即结束

        MyThread thread = new MyThread();
        thread.start();

        MyThread thread1 = new MyThread();
        thread1.setDaemon(true); // 设置thread1线程为守护线程
        thread1.start();
    }
}
