package test_3;

public class test3_1_3 {
    public static void main(String[] args) {
        int []arr={56,89,70,23,26,78};
        int sum = arr[0];
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]>sum){
                sum = arr[i];
            }
        }
        System.out.println(sum);
    }
}
