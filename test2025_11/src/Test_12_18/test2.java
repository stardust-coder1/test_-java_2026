package Test_12_18;
import java.util.Arrays;
public class test2 {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6};
        int []arr1=new int[arr.length];
        int [] arr2 = new int [arr.length];
        int arr1index = 0;
        int arr2index = 0;
        for (int num : arr) {
            if (num % 2 != 0) {
                arr1[arr1index++] = num;
            } else {
                arr2[arr2index++] = num;
            }
        }
        int []result = new int [arr.length];
        for(int i = 0;i<arr1index;i++)
        {
            result[i]=arr1[i];
        }
        for(int i = 0;i<arr2index;i++)
        {
            result[arr1index+i]=arr2[i];
        }
        System.out.println("更改后的数组为:");
        System.out.println(Arrays.toString(result));
    }
}
