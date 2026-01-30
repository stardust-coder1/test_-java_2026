package test_1;

public class test_1_30_2 {
    public static int not(int [] nums){
        int result = 0;
        for(int num:nums){
            result^=num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr ={1,1,2,3,3};
        int a = not(arr);
        System.out.println(a);
    }
}
