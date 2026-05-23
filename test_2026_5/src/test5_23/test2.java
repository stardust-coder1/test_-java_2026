package test5_23;

public class test2 {
    //## 练习题 3：泛型方法实现数组交换
    //题目 ：写一个泛型方法，交换数组中两个位置的元素
    //String[] arr = {"A", "B", "C"};
    //swap(arr, 0, 2);
    //// 交换后变成: ["C", "B", "A"]
    //
    //Integer[] nums = {1, 2, 3, 4};
    //swap(nums, 1, 3);
    //// 交换后变成: [1, 4, 3, 2]
    public  static <T> void printArr(T []args){
        swap(args,0,2);
        for(T num:args){
            System.out.println(num);
        }


    }

    private static <T>void swap(T[] arr, int a, int b) {
        T temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static void main(String[] args) {
        Integer []arr={1,2,3,4};
        printArr(arr);

    }
}

