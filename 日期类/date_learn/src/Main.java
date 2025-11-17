import java.sql.SQLOutput;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) throws ParseException {//TIP 当文本光标位于高亮显示的文本处时按 <shortcut actionId="ShowIntentionActions"/>
        // 查看 IntelliJ IDEA 建议如何修正。

        // Date
        // 1秒 = 1000毫秒
        // 电脑的原始时间： 1970.1.1 0：:0：:0
        // 中国在东八区，标准时间+8小时

        // 电脑的当前时间
        Date date =new Date();
        System.out.println(date);
        // 从电脑的原始时间（1970.1.1 0：:0：:0） + 8个小时（中国时区） + 参数（long,毫秒）后的时间
        Date date1 = new Date(0L);
        System.out.println(date1);
        // 从电脑的原始时间（1970.1.1 0：:0：:0） + 8个小时（中国时区） + 1小时（long,毫秒）后的时间
        Date date2 = new Date(3600 * 1000L);
        System.out.println(date2);
        System.out.println("------------------------");

        // Date的成员方法：
        // getTime: 获取Date对象的毫秒值
        // setTime: 设置Date对象的毫秒值

        // 注意：
        // 1.getTime,是根据构造函数所设置的那个时间
        // 2.setTime,是根据电脑时间原点的

        Date date3 = new Date();
        System.out.println(date3.getTime());
        System.out.println(System.currentTimeMillis());
        Date date4 = new Date();
        date4.setTime(0L);
        System.out.println(date4);


        // 时间的格式化和解析
        // 格式化： 将Date对象转化为一定格式的String对象
        // 解析： 格式化反过来

        // 格式化
        Date date5 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = simpleDateFormat.format(date5);// 格式化
        System.out.println(format);
        // 解析
        String time = "2025-02-24";
        SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyy-MM-dd");
        Date parse = simpleDateFormat1.parse(time); // 解析【格式一定要对应，否则异常】
        System.out.println(parse);
        System.out.println("------------------------");
        // 需求：有个活动，开始时间是2025-11-11 0:0:0 结束时间是2025-11-11 0:10:0 有两个人参加的活动分别为：
        //      小皮2025-11-11 0:03:47 小花2025-11-11 0:10:11 问：他俩参加活动的状态是？

        String start = "2025-11-11 0:0:0";
        String end = "2025-11-11 0:10:0";

        String pi = "2025-11-11 0:03:47";
        String hua = "2025-11-11 0:10:11";

        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        long startTime = simpleDateFormat2.parse(start).getTime();
        long endTime = simpleDateFormat2.parse(end).getTime();

        long piTime = simpleDateFormat2.parse(pi).getTime();
        long huaTime = simpleDateFormat2.parse(hua).getTime();
        if (piTime >= startTime && piTime <=endTime){
            System.out.println("皮成功");
        }else{
            System.out.println("皮失败");
        }
        if (huaTime >= startTime && huaTime <=endTime){
            System.out.println("花成功");
        }else{
            System.out.println("花失败");
        }
    }
}