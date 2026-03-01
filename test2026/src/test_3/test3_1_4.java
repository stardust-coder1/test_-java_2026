package test_3;
import java.util.Arrays;

public class test3_1_4 {
    public static void main(String[] args) {
        int []arr = {1,5,7,3,2,9,10,8};
        Arrays.sort(arr);
        for (int i = 0; i <arr.length ; i++) {
            System.out.println(arr[arr.length-i-1]);
        }
    }

}
