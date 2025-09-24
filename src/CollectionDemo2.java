import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;

public class CollectionDemo2 {
    public static void main(String[] args) {
        // Collection 三种遍历方式：
        //迭代器遍历 增强for遍历 lambda遍历
        Collection<String> coll = new ArrayList<>();
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");

        //1.迭代器遍历

        System.out.println("======迭代器遍历========");
        Iterator<String> iterator = coll.iterator(); //一开始指针指在0索引处
        while(iterator.hasNext()) {                  //hasNext判断所指位置是否为空
            String str = iterator.next();            //next获取当前所指元素并把指针移向下一位
            System.out.println(str);
        }
        //一次hasNext 对应一次 next
        //遍历结束后指针不会复位 要再遍历则重新获取迭代器
        //遍历过程中不能调用集合的方法进行增删 否则会报关联性异常
        //遍历过程可以使用迭代器的remove方法进行删除 但是没有方法可以增加
        System.out.println("======迭代器遍历过程中删除========");
        Iterator<String> iterator2 = coll.iterator(); // 不会复位 只能再获取一个迭代器
        while(iterator2.hasNext()) {
            String str = iterator2.next();
            if (str.equals("bbb")){
                iterator2.remove();//删除最后一次返回的元素而不是指针所指元素
            }
        }
        Iterator<String> iterator3 = coll.iterator();
        while (iterator3.hasNext()) {
            String str = iterator3.next();
            System.out.println(str);
        }
        //2.增强for遍历  str是用于接收元素的局部变量 改str不会改变集合中的元素
        //故增强for只能用于遍历
        System.out.println("======增强for遍历========");
        for (String str : coll) {
            System.out.println(str);
        }
        System.out.println("======尝试修改========");
        for (String str : coll) {
            str = "eeee";
        }

        for (String str : coll) {
            System.out.println(str);
        }

        //3.Lambda表达式遍历
        //只能用于遍历
        System.out.println("======Lambda表达式遍历========");
        //底层用for循环遍历并得到每一个元素后传递给accept方法
        /*coll.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });*/
        coll.forEach(s ->System.out.println(s));
    }


}
