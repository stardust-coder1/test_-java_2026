package test5_10;

import java.util.ArrayList;
import java.util.Collection;

public class test5 {
    public static void main(String[] args) {
        //练习题 2
        //要求：
        //定义 Car 类：品牌 brand、价格 price
        //用 Collection<Car>、new ArrayList<>()
        //添加 3 辆汽车对象
        //额外多练一个方法：clear() 清空集合
        //顺序完成：
        //打印集合大小
        //判断是否包含某一辆车
        //清空集合
        //再次判断 isEmpty() 看是不是空
        //再次打印 size
        Collection<Car>coll = new ArrayList<>();
        Car c1 = new Car("xiaomi",10);
        Car c2 = new Car("xiaomi",10);
        Car c3 = new Car("xiaomi",10);
        coll.clear();
        System.out.println(coll.isEmpty());
        System.out.println(coll.size());
    }
}
