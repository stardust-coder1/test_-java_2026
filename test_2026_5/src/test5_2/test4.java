package test5_2;
import java.util.Scanner;
public class test4 {
    //题目 2
    //用递归实现：打印 1~n 数字例如：输入 n=4，控制台依次输出
    //plaintext
    //1
    //2
    //3
    //4
    //要求：
    //写递归方法 public static void printNum(int n)
    //在 main 里调用测试 n=6
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        factorial(num);
    }
    public static void factorial(int num){

        if(num==0){
            return;
        }
        factorial(num-1);
        System.out.print(num+" ");
    }
}
