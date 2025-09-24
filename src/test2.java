import java.util.ArrayList;
import java.util.Collections;

public class test2 {
    public static void main(String[] args) {
        //带概率点名：70%抽男生 30%抽女生
        //创建一个集合储存七个0 三个1 随机抽一个元素 抽到1就抽女生 否则抽男生
        ArrayList<Integer> list1 = new ArrayList<>();
        Collections.addAll(list1,0,0,0,0,0,0,0,1,1,1);
        Collections.shuffle(list1);
        Integer sex = list1.get(0);
        //创建两个集合分别存储男和女的名字
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<String> list3 = new ArrayList<>();
        Collections.addAll(list2,"王贵", "黄凯","秦明","赵时");
        Collections.addAll(list3,"徐爽", "黄琳","陈寒","花勉");

        //判断抽取到的元素是1还是0 从而决定抽男还是女
        if (sex == 0) {
            //从男生里抽
            Collections.shuffle(list2);
            System.out.println("被抽到是男生->" + list2.get(0));
        }else {
            //从女生抽
            Collections.shuffle(list3);
            System.out.println("被抽到的是女生->" + list3.get(0));
        }


    }

}
