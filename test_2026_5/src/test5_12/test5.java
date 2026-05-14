package test5_12;

import java.util.ArrayList;

public class test5 {
    public static void main(String[] args) {
        //题目 1：基础遍历（最简单）
        //创建 ArrayList<String>，添加元素："高数","英语","Java","计算机"
        //要求：用 Lambda 表达式 + forEach 把所有元素一行一行打印出来。
        ArrayList<String> coll = new ArrayList<>();
        coll.add("高数");
        coll.add("英语");
        coll.add("Java");
        coll.add("计算机");
        coll.forEach(s->System.out.println(s));
    }
}
