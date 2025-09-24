import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class test3 {
    public static void main(String[] args) {
        //不重复点名 全部点完再从头开始
        //创建人名集合
        ArrayList<String> nameList = new ArrayList<>();
        Collections.addAll(nameList, "王贵", "黄凯", "秦明", "赵时",
                "徐爽", "黄琳", "陈寒", "花勉");

        //定义已进行轮数
        int count = 1;
        //定义要进行轮数 ***要改轮数改这里***
        final int CNT = 6;
        while (count <= CNT){
            System.out.println("=======第" + count +"轮点名开始了=======");
            //创建一个临时集合
            ArrayList<String> list = new ArrayList<>();
            //将名单复制到临时集合中
            list.addAll(nameList);
            //利用临时集合进行点名 点完就删名
            while (list.size() > 0) {
                Random random = new Random();
                System.out.println(list.remove(random.nextInt(list.size())));
            }
            //一轮结束 已进行轮数+1
            count++;
        }

    }
}
