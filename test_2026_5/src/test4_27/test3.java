package test4_27;
import java.util.Scanner;
public class test3 {
    public static void main(String[] args) {
        int []arr = {2,5,8,12,16,23,38,56,72,91};
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        System.out.println(binarySearch(arr, target));
    }
    public static int binarySearch(int []array,int target){
        int min = 0;
        int max = array.length-1;
        while(true){
            //查找范围消失，没找到，数组中不存在这个数
            if(min>max){
                return -1;
            }
            //计算中间位置
            int mid = (min+max)/2;
            //1.中间值就是目标值
            if(array[mid]==target){
                return mid;
            }
            //2.目标值比中间值大
            else if(array[mid]<target){
                min = mid+1;
            }
            //3.目标值比中间值小
            else{
                max = mid-1;
            }
        }
    }
}
