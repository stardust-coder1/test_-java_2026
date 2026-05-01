package test4_30;

public class test4 {
    public class SelectionSortOptimized {
    }
    public static void main(String[] args) {
        int[] arr = {64, 25, 12, 22, 11};

        int left = 0;   // 未排序部分的左边界
        int right = arr.length - 1;  // 未排序部分的右边界

        while (left < right) {
            int minIndex = left;
            int maxIndex = left;

            // 在未排序部分找最小和最大值
            for (int j = left; j <= right; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }

            // 将最小值放到左边，最大值放到右边
            int temp = arr[left];
            arr[left] = arr[minIndex];
            arr[minIndex] = temp;

            // 如果最大值的索引就是 left，需要调整
            if (maxIndex == left) {
                maxIndex = minIndex;
            }

            temp = arr[right];
            arr[right] = arr[maxIndex];
            arr[maxIndex] = temp;

            left++;
            right--;
        }

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

}
