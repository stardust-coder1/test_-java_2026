package test_1;
import java.util.Arrays;
public class test1_30_3 {
    public static int shuzu(int [] arr){
        Arrays.sort(arr);
        int i = (0+arr.length-1)/2;
        return arr[i];
    }

    public static void main(String[] args) {
        int [] array={1,1,1,1,1,2,2,2};
        int a = shuzu(array);
        System.out.println(a);
    }

}
