package test4_30;

public class test1 {
    //### 题目一：基础版 - 整数数组升序排序 需求：
    //给定一个整数数组，使用冒泡排序将其按升序排列。
    // 示例：
    //```
    //输入：[64, 34, 25, 12, 22, 11, 90]
    //输出：[11, 12, 22, 25, 34, 64, 90]
    //``` 要求：
    //1. 实现基础版冒泡排序（不使用优化）
    //2. 输出排序后的数组
    public static void main(String[] args) {
        int []arr = {64,34,25,12,22,11,90};
        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length-1-i; j++) {
                if(arr[j]>arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1]= arr[j];
                    arr[j]=temp;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+",");
        }
    }
}
