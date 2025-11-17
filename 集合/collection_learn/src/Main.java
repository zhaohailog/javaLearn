import java.util.ArrayList;
import java.util.Arrays;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {

        // 集合和数组的特点：
        // 集合的长度可变，可以自动扩容； 数组的长度固定；
        // 数组可以存储基本数据类型和引用数据类型；
        // 集合只能存储引用数据类型，如果说要存储基本数据，用其对应的包装类替换；

        int [] intArray = {1,2,3,4,5,6,7,8,9,10};
        String [] stringArray = {"a","b","c","d","e","f"};
        // 数组打印，用Arrays的静态方法toString,否则打印地址
        System.out.println(Arrays.toString(intArray));
        System.out.println(Arrays.toString(stringArray));


        ArrayList<String> stringArrayList = new ArrayList<>();
        stringArrayList.add("Hello");
        stringArrayList.add("World");
        stringArrayList.add("Java");

        ArrayList<Integer> integerArrayList = new ArrayList<>();
        integerArrayList.add(1);
        integerArrayList.add(2);
        integerArrayList.add(3);

        System.out.println(stringArrayList);
        System.out.println(integerArrayList);
    }
}