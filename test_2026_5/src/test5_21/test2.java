package test5_21;
import java.util.ArrayList;
import java.util.HashSet;
public class test2 {
    //去除arraylist中重复的元素
    //ArrayList<Integer> list = new ArrayList<>();
    //list.add(1);
    //list.add(2);
    //list.add(2);
    //list.add(3);
    //list.add(3);
    //list.add(3);
    //
    //// 去除重复后应该变成: [1, 2, 3]
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(3);
        list.add(3);
        list.add(3);

        // 去重核心代码
        // 去重核心代码
        HashSet<Integer> set = new HashSet<>(list);
        list.clear();
        list.addAll(set);

        System.out.println(list);

    }
}
