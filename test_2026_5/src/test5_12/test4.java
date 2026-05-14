package test5_12;

import java.util.ArrayList;
import java.util.Collection;

public class test4 {
    public static void main(String[] args) {
        //练习 3：Lambda 表达式遍历
        //题目
        //创建 ArrayList<String>，存："张三","李四","王五"
        //用 Lambda forEach 一行遍历输出所有名字。
        ArrayList<String>coll = new ArrayList<>();
        coll.add("张三");
        coll.add("李四");
        coll.add("王五");
        coll.forEach(s -> System.out.println(s));
    }
}
