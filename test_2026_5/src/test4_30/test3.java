package test4_30;

public class test3 {
    //### 基础版 - 整数数组升序排序 需求：
    //给定一个整数数组，使用选择排序将其按 升序 排列。
    //输入：[64, 25, 12, 22, 11]
    //输出：[11, 12, 22, 25, 64]
    public static void main(String[] args) {
        int []arr = {64,25,12,22,11};
        for (int i = 0; i < arr.length; i++) {
            int minIndex = i;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[minIndex] > arr[j]) {
                    minIndex = j;

                }
            }
            //将找的的最小值与第i个值交换
            int temp = arr[minIndex];
            arr[minIndex]=arr[i];
            arr[i]=temp;
        }
        for (int k = 0; k < arr.length; k++) {
            System.out.println(arr[k]);
        }
    }
}
