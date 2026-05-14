package test5_12;

import java.util.ArrayList;
import java.util.Collection;

public class test3 {
    public static void main(String[] args) {
        //练习 2：增强 for 循环遍历
        //题目
        //定义 Collection<Integer>，添加 5 个数字：11,22,33,44,55
        //只能用 增强 for 循环 遍历，打印每一个元素。
        Collection <Integer>coll = new ArrayList<>();
        coll.add(11);
        coll.add(22);
        coll.add(33);
        coll.add(44);
        coll.add(55);
        for (int num : coll) {
            System.out.println(num);

        }
    }
}
