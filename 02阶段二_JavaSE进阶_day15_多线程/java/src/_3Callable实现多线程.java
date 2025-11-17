import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class _3Callable实现多线程 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // 创建callable对象,call方法实现多线程执行的代码
        MyCallable myCallable = new MyCallable();
        // 创建FutureTask对象,能获取多线程结束结果
        FutureTask<String> futureTask = new FutureTask<>(myCallable);
        // 创建Thread对象
        Thread thread = new Thread(futureTask);
        // 开启新线程
        thread.start();

        // 获取多线程结果。必须要放在start方法之后，否则会一直等待
        String s = futureTask.get();
        System.out.println(s);
    }
}

class MyCallable implements Callable<String> {

    @Override
    public String call() throws Exception {
        for (int i = 0; i < 10; i++) {
            System.out.println("表白" + i);
        }
        return "成功";
    }
}
