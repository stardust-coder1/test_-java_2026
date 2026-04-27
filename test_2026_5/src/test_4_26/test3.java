package test_4_26;
import java.util.ArrayList;//集合
public class test3 {
    public static void main(String[] args) {
        int []arr = {131,27,178,81,103,23,7,79};
        int target = 81;
        System.out.println(basicSearch(arr,target));
    }
    public static int basicSearch(int[] arr,int number){
        ArrayList<Integer>list=new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==number){
                return i;
            }
        }
        return -1;
    }


}
