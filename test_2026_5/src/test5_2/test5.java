package test5_2;

public class test5 {
        //用递归实现：求 1~n 的累加和例如：输入 n=5，计算 1+2+3+4+5，输出 15要求：
        //写一个递归方法 public static int sum(int n)
        //在 main 方法调用测试 n=5、n=10
        public static void main(String[] args) {
            int n = 5;
            int num = factorial(5);
            System.out.println(num);

        }
        public static int factorial(int n){
            if(n == 1){
                return 1;
            }
            return n+factorial(n-1);
        }



}
