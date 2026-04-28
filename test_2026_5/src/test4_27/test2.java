package test4_27;
import java.util.ArrayList;
public class test2 {
    public static void main(String[] args) {
        int []arr = {23,3,56,78,81,26,90,87,76,81};
        int target = 81;
        System.out.println(basicResearch(arr,target));
    }
    public static int basicResearch(int array[],int target){
        //当要输出的数据大于1时，创建集合便于输出索引值
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if(array[i]==target){
                list.add(i);
            }
        }
        return list.size();
    }
}
