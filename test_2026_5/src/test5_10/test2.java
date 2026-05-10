package test5_10;

import java.util.ArrayList;
import java.util.Collection;
public class test2 {
    public static void main(String[] args) {
        Collection <String> coll = new ArrayList<>();
        //1.添加元素
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        System.out.println(coll);
        //2.清空元素
        coll.clear();
        System.out.println(coll);
        //3.删除,因为collection的定义的是共性方法，所以不能用索引删除元素
        //返回值是布尔类型
        System.out.println(coll.remove("aaa"));
        //
        System.out.println(coll);
    }
}
