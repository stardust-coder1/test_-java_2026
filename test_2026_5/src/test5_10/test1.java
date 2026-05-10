package test5_10;
import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 用 [ ] , 作为分隔符
        sc.useDelimiter("[\\[\\], ]+");

        // 先读数组长度（如果不知道长度，可以先读所有数字再处理）
        System.out.print("请输入数组（如：[1,8,6,2,5,4,8,3,7]）：");
        // 先读一个没用的空值（因为开头的 [ 会被当成分隔符）
        sc.next();

        // 假设数组长度为9
        int len = 9;
        int[] height = new int[len];
        for (int i = 0; i < len; i++) {
            height[i] = sc.nextInt();
        }

        System.out.println("你输入的数组是：");
        for (int num : height) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
