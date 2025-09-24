import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Consumer;

public class ListDemo2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("aaa");//父类方法
        list.add("bbb");
        list.add("ccc");
        //List 遍历方式
        //迭代器遍历 增强for遍历 lambda遍历 Collection 三种遍历方式
        System.out.println("=======迭代器遍历======");
        Iterator<String> iterator = list.iterator();
        while(iterator.hasNext()) {
            String str = iterator.next();
            System.out.println(str);
        }

        System.out.println("=======增强for遍历======");
        for (String string : list) {
            System.out.println(string);
        }

        System.out.println("=======lambda表达式遍历======");
        list.forEach(s-> System.out.println(s));

        //List 特有的遍历方式
        //普通for循环遍历 因为List有索引
        //列表迭代器遍历 与迭代器类似 但新增add方法可以在遍历过程添加元素
        System.out.println("=======普通for循环遍历======");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.println("=======列表迭代器遍历======");
        ListIterator<String> it = list.listIterator();
        while (it.hasNext()) {
            String str = it.next();//获取完aaa指针指向下一个元素bbb
            if (str.equals("aaa")) {
                it.add("ddd");//添加在指针所知元素的前面，指针还是指在bbb
                it.previous();
                it.remove();//删除next最后返回的元素aaa，此时指针应该指在aaa的后一位，故调用previous
                break;
            }
        }
        while (it.hasNext()) {
            String str = it.next();
            System.out.println(str);//输出bbb
            break;
        }
        System.out.println(list);
    }
}
