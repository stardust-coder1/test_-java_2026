public class ArraySort {
    //编写一个方法，接收一个数组，并排序，排序使用冒泡排序，从大到小排序
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    //编写一个方法，接受一个数组，并打印数组元素
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    //编写一个main方法，测试bubbleSort方法，并打印
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 2};
        printArray(arr);
        bubbleSort(arr);
        printArray(arr);
    }

}
