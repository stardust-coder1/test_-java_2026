package test5_10;

import java.util.ArrayList;
import java.util.Collection;

public class test4 {
    //练习题 1
    //要求：
    //定义 Person 类：姓名 name、年龄 age
    //使用 Collection 接口、ArrayList 实现类
    //创建 3 个 Person 对象，添加到集合
    //调用：
    //contains() 判断是否包含一个新的 Person 对象（内容一样）
    //isEmpty() 判断集合是否为空
    //size() 打印集合元素个数
    //输出每一个判断 / 结果
    public static void main(String[] args) {
        Collection<Person> coll= new ArrayList<>();
        Person p1 = new Person("zhangsan",23);
        Person p2 = new Person("lisi",23);
        Person p3 = new Person("zhangwu",25);
        //添加元素
        coll.add(p1);
        coll.add(p2);
        coll.add(p3);
        Person p4 = new Person("zhangsan",23);
        //contains() 判断是否包含一个新的 Person 对象（内容一样）
        System.out.println(coll.contains(p4));
        System.out.println(coll.isEmpty());
        System.out.println(coll.size());

    }
}
