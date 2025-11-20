package test;

// 类名首字母大写（规范）
public class test11_20_1 {
    // 直接在外部类中定义静态方法
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // 主方法直接放在外部类（程序入口）
    public static void main(String[] args) {
        int num = 97;
        System.out.println(num + " 是素数吗？" + isPrime(num));
    }
}