import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class test1 {
    public static void main(String[] args) {
        //随机点名

        //创建集合
        ArrayList<String> list1 = new ArrayList<>();
        //添加人名
        list1.add("王明");
        list1.add("李阳");
        list1.add("赵鼎");
        list1.add("杨福");
        list1.add("张景");
        //打印人名单
        System.out.println(list1);

        //点名方法一：
        //打乱集合
        Collections.shuffle(list1);
        //拿集合第一个元素
        System.out.println(list1.get(0));

        //点名方法二：
        //生成随机索引并获取元素
        Random r = new Random();
        System.out.println(list1.get(r.nextInt(list1.size())));

    }
}
