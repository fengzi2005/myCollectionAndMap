import java.util.*;

public class test4 {
    public static void main(String[] args) {
        //集合嵌套练习
        //利用Map集合实现省市关联
        //创建市集合
        ArrayList<String> list1 = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<String> list3 = new ArrayList<>();
        Collections.addAll(list1,"南京市","扬州市","苏州市","无锡市","常州市");
        Collections.addAll(list2,"武汉市","孝感市","十堰市","宜昌市","鄂州市");
        Collections.addAll(list3,"石家庄市","唐山市","烟台市","保定市","张家口市");
        //创建Map集合
        Map<String,ArrayList<String>> map = new HashMap<>();
        map.put("江苏省",list1);
        map.put("湖北省",list2);
        map.put("河北省",list3);

        //遍历集合
        Set<Map.Entry<String, ArrayList<String>>> entries = map.entrySet();
        for (Map.Entry<String, ArrayList<String>> entry : entries) {
            String province = entry.getKey();
            ArrayList<String> city = entry.getValue();
            System.out.println(province + "=" + city);
        }
    }



}
