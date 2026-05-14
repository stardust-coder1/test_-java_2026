package test5_12;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
public class test2 {
    //练习 1：Collection + 迭代器遍历（必用 Iterator）
    //题目
    //创建 Collection<String> 集合，添加 4 个字符串：
    //"java" "python" "c++" "go"
    //必须用 迭代器 Iterator 遍历输出所有元素。
    public static void main(String[] args) {
        Collection<String> coll =new ArrayList<>();
        coll.add("java");
        coll.add("python");
        coll.add("c++");
        coll.add("go");
        Iterator <String>it =coll.iterator();
        while(it.hasNext()){
            String str = it.next();
            System.out.println(str);
        }

    }
}
