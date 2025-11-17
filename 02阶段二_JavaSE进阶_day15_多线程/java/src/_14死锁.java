public class _14死锁 {

    public static void main(String[] args) {
        // 下面的状况出现死锁的问题：
        // 线程1进入，ob1关，等ob2开
        // 线程2进入，ob2关, 等ob1开
        // 互相等待，导致死锁
        // 解决方案： 防止锁的嵌套！！！！！！
        Object ob1 = new Object();
        Object ob2 = new Object();
        new Thread(() -> {
            synchronized (ob1){
                synchronized (ob2){
                    System.out.println("线程1运行代码");
                }
            }

        }).start();
        new Thread(() -> {
            synchronized (ob2){
                synchronized (ob1){
                    System.out.println("线程2运行代码");
                }
            }

        }).start();
    }
}

