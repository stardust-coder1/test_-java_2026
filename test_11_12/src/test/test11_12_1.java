package test;

public class test11_12_1 {
    public static  boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        // 优化：只检查到√n（用i*i <= n 避免计算平方根，更高效）
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args){
        int num = 97;
        System.out.println(num+((isPrime(num))?"是素数":"不是素数"));
    }
}
