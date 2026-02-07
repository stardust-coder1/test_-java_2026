package test_2;

// 统计小于n的质数个数的类
public class test2_7_1 {
    // 程序入口方法（Java规定的固定格式，必须有）
    public static void main(String[] args) {
        // 测试用例：统计小于10的质数个数（预期结果：4，质数为2、3、5、7）
        int n = 10;
        // 调用统计质数的方法
        int primeCount = countPrimes(n);
        // 打印结果，方便查看
        System.out.println("小于 " + n + " 的质数个数是：" + primeCount);
    }

    // 核心方法：统计小于n的质数总数
    public static int countPrimes(int n) {
        // 边界处理：n≤2时，没有质数
        if (n <= 2) {
            return 0;
        }

        int count = 0; // 计数器，记录质数个数
        // 遍历2到n-1的所有数，逐个判断是否为质数
        for (int i = 2; i < n; i++) {
            if (isPrime(i)) { // 调用判断质数的方法
                count++; // 是质数则计数器+1
            }
        }
        return count; // 返回最终统计结果
    }

    // 辅助方法：判断单个数字num是否为质数
    public static boolean isPrime(int num) {
        // 1及以下的数不是质数
        if (num <= 1) {
            return false;
        }
        // 2和3是最小的质数，直接返回true
        if (num == 2 || num == 3) {
            return true;
        }
        // 偶数或能被3整除的数（除2、3外），不是质数
        if (num % 2 == 0 || num % 3 == 0) {
            return false;
        }
        // 验证6n±1的数（质数的分布规律），直到num的平方根
        for (int j = 5; j * j <= num; j += 6) {
            if (num % j == 0 || num % (j + 2) == 0) {
                return false;
            }
        }
        // 所有条件都通过，说明是质数
        return true;
    }
}