package test5_2;

public class test2 {
    //练习题 2
    //需求：定义数组 {38, 15, 27, 42, 8}用插入排序做升序排序，遍历输出每一个元素。
    public static void main(String[] args) {
        int []arr = {38, 15, 27, 42, 8};
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int j = i-1;
            while (j>=0&&arr[j]>current){
                arr[j+1]=arr[j];
                j--;

            }
            arr[j+1]=current;
        }
        for(int num :arr){
            System.out.print(num+" ");
        }
    }
}
