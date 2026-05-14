package test5_12;

import java.util.ArrayList;

public class test6 {
    public static void main(String[] args) {
        //题目 2：Lambda 做元素过滤输出
        //创建 ArrayList<Integer>，存入：10,15,20,25,30,35,40
        //要求：用 Lambda 遍历，只打印大于 20 的数字。
        //提示格式参考：
        //java
        //运行
        //list.forEach(num -> {
        //    // 判断，满足条件再打印
        //});
        ArrayList<Integer>coll = new ArrayList<>();
        coll.add(10);
        coll.add(15);
        coll.add(20);
        coll.add(25);
        coll.add(30);
        coll.add(35);
        coll.add(40);
        coll.forEach(num->{if(num>20)
        System.out.println(num);});
    }
}
