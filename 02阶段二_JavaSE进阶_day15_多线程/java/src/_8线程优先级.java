public class _8线程优先级 {
    public static void main(String[] args) {
        // 优先级：1-10 默认值: 5  只是概率（概率不是100%），不是必然结果
        MyRunnable1 myRunnable1 = new MyRunnable1();
        Thread t1 = new Thread(myRunnable1);
        t1.setPriority(1); // 设置优先级
        int priority = t1.getPriority(); // 获取优先级
        System.out.println(priority);
        t1.start();
    }
}
