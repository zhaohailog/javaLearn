public class _15生产者消费者模式 {
    public static void main(String[] args) {
        // 生产者消费者模式：能够很好的理解多线程处理资源的合理性，安全性，调度规则
        Fooder fooder = new Fooder();
        Koker koker = new Koker();

        fooder.start();
        koker.start();
    }
}


// 桌子类
class Desk {
    public static boolean flag = true; // 状态，判断桌子是否为空
    public static int count = 10; // 汉堡包个数（资源数量）
    public static Object object = new Object(); // 锁对象
}

// 消费者
class Fooder extends Thread {
    @Override
    public void run() {
        while (true) {
            // 同步锁，相同的锁对象，保证生产和消费线程安全操作数据
            synchronized (Desk.object) {
                // 资源为空，跳出循环 （线程释放）
                if (Desk.count == 0) {
                    break;
                } else {
                    // 有资源
                    if (Desk.flag) {
                        // 资源消耗
                        System.out.println("吃货在吃");
                        // 吃完，状态改成无
                        Desk.flag = false;
                        // 通知生产线程
                        Desk.object.notifyAll();
                        Desk.count--; // 资源减1
                    } else {
                        try {
                            Desk.object.wait(); // 没资源，等待
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }
    }
}

// 生产者
class Koker extends Thread {
    @Override
    public void run() {
        while (true) {
            synchronized (Desk.object) {
                if (Desk.count == 0) {
                    // 资源空，线程释放
                    break;
                } else {
                    if (!Desk.flag) {
                        // 没有资源，生产
                        System.out.println("生产汉堡包");
                        Desk.flag = true; // 变成有
                        Desk.object.notifyAll(); // 通知消费者有资源了
                    } else {
                        try {
                            Desk.object.wait(); // 有资源，等待消费者吃完
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }
    }
}
