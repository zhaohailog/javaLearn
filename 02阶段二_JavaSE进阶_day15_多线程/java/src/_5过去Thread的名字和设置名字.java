public class _5过去Thread的名字和设置名字 {
    public static void main(String[] args) {
        MyThread myThread = new MyThread("fuck1");
        // 设置线程名字
//        myThread.setName("fuck");
        myThread.start();
    }
}

