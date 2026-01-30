package test_1;
import java.util.Arrays;
public class test1_30_1 {
    public static int [] two(int []nums,int target){
        for(int i = 0;i<nums.length;i++){
            for(int j = i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target)
                    return new int[]{i,j};
            }
        }
        throw new IllegalArgumentException("数组中不存在两个数的和等于目标值 target");
    }

    public static void main(String[] args) {
        int []arr = {2,3,4,5,6,7,8};
        int target = 5;
        int []result = two(arr,target);
        System.out.println(Arrays.toString(result));
    }
}
