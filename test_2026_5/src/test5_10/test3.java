package test5_10;


import java.util.ArrayList;
import java.util.Collection;


public class test3 {
    public static void main(String[] args) {
        Collection<Student> coll = new ArrayList<>();
        //创建三个学生对象
        Student s1 = new Student("zhangsan",23);
        Student s2 = new Student("lisi",22);
        Student s3 = new Student("wangwu",25);
        //把对象添加到学生对象中
        coll.add(s1);
        coll.add(s2);
        coll.add(s3);
        //判断集合的一个对象是否包含
        Student s4 = new Student("zhangsan",23);
        coll.contains(s4);

        boolean result1 = coll.contains("bbb");
        System.out.println(result1);
        //5.判断集合是否为空
        boolean result2 = coll.isEmpty();
        System.out.println(result2);
        //6.获取集合长度
        int size = coll.size();
        System.out.println(size);

    }
}