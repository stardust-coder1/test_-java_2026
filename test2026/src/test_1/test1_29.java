package test_1;

public class test1_29 {

        public static int[] bubbleSort(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
            return arr;
        }

        public static void main(String[] args) {
            int[] arr = {20, 10, 25, 28, 1, 2, 3, 4, 5, 6, 7, 8, 9};
            // 调用冒泡排序，接收排序后的数组
            int[] array = bubbleSort(arr);

            // 打印排序后的数组
            System.out.print("排序后的数组：");
            for (int num : array) {
                System.out.print(num + " ");
            }
        }
    }


