import java.util.ArrayList;
import java.util.List;

public class ListDemo1 {
    public static void main(String[] args) {
        //List集合特点： 有序：存和取顺序一致；有索引；元素可重复；
        //list是Collection的子类 继承它的方法
        List<String> list = new ArrayList<>();
        list.add("aaa");//父类方法
        list.add("bbb");
        list.add("ccc");
        list.add("aaa");
        //List特有方法
        //1.add() 参数1：索引 参数2：元素 向指定索引处插入指定元素 指定位置开始元素后移
        System.out.println("=====add=======");
        list.add(0,"eee");
        System.out.println(list);
        //2.remove() 参数：索引 删除指定位置的元素 返回被删除元素 指定位置开始元素前移
        System.out.println("=====remove=======");
        String removeStr = list.remove(3);
        System.out.println(removeStr);
        System.out.println(list);
        //调用Collection中的remove方法
        System.out.println("=====remove细节=======");
        List<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.remove(1);
        //直接传int会匹配成指定索引的方法
        System.out.println(list1);
        //传入Interger才会匹配Collection的删除方法
        //优先匹配参数类型一致的方法
        Integer integer = Integer.valueOf(1);
        list1.remove(integer);
        System.out.println(list1);

        //3.set方法修改指定索引处的元素 返回被修改元素
        System.out.println("=====set=======");
        String str = list.set(3, "ccc");
        System.out.println(str);
        System.out.println(list);

        //4.get方法获取指定索引处的元素
        System.out.println("=====get=======");
        String str2 = list.get(2);
        System.out.println(str2);
    }
}
