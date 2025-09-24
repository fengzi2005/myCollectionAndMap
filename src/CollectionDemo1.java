import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo1 {
    public static void main(String[] args) {
        //1. Collection 是单列集合的祖宗接口
        Collection<String> coll = new ArrayList<>();

        //2.add添加元素 添加成功返回true 否则反之
        //1）往List系列集合中添加，则永远返回true
        //2）往Set系列集合中添加，添加成功返回true，失败返回false，因为Set系列集合不允许重复
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        System.out.println(coll);

        //3.clear清空集合
        coll.clear();
        System.out.println(coll);

        //4.remove删除元素
        // Collection的remove是共性方法，无法指定索引，只能指定元素
        // 删除成功返回true 失败（元素不存在）返回false
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        coll.remove("aaa");
        System.out.println(coll);

        //5.contains 方法判断是否包含元素 返回true/false
        //底层用的是equals方法，所以如果集合存的是自定义类的对象，那么要重写equals方法
        System.out.println(coll.contains("bbb"));

        //6.isEmpty()判断集合是否为空 返回true/false
        System.out.println(coll.isEmpty());

        //7.size() 判断集合长度
        int size = coll.size();
        System.out.println(size);
    }
}
