public class 异常 {

    public static void main(String[] args) {
        // 可以多个catch捕获。父类的在下
        // 出现异常捕获不到，那该崩还是崩
        // 多个异常，多个catch
        try {
            // 异常可能出现
            blArray();
        } catch (NullPointerException e){
            // 空指针异常
            System.out.println("数组不能为null NullPointerException");
//            System.out.println(e.getMessage()); // null
//            System.out.println(e.toString()); // java.lang.NullPointerException
            e.printStackTrace();
        } catch (Exception e) {
            // 异常捕获后的处理逻辑
            System.out.println("数组不能为null Exception");
            System.out.println(e.getMessage());
            System.out.println(e.toString());
            e.printStackTrace();
        }
        System.out.println("啊哈哈");
    }

    public static void blArray(){
        int[] arr = null;
        if(arr == null){
            // 空指针异常 抛出
            throw new NullPointerException();
        }else {
            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
            }
        }
        System.out.println("fuck");
    }
}
