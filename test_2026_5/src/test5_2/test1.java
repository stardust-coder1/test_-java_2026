package test5_2;

public class test1 {
    //练习题 1
    //需求：定义数组 {5, 2, 9, 1, 5, 6}用插入排序做升序排序，最后遍历打印数组。
    public static void main(String[] args) {
        int []arr = {5, 2, 9, 1, 5, 6};
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int j = i-1;
            while(j>=0&&arr[j]<current){
                //交换位置
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=current;
        }
        for(int num:arr){
            System.out.println(num+" ");
        }
    }
}
