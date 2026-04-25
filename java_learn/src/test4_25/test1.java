package test4_25;

public class test1 {
    public boolean completePrime(int num) {
        // 首先判断num本身是否是素数
        if (!isPrime(num)) {
            return false;
        }
        
        // 检查所有前缀（从左开始的所有连续子串）
        int temp = num;
        while (temp >= 10) {
            temp /= 10;  // 去掉最后一位，得到前缀
            if (!isPrime(temp)) {
                return false;
            }
        }
        
        // 检查所有后缀（从右开始的所有连续子串）
        temp = num;
        while (temp >= 10) {
            temp %= 10;  // 去掉第一位，得到后缀
            if (!isPrime(temp)) {
                return false;
            }
        }
        
        // 所有前缀和后缀都是素数
        return true;
    }
    
    // 辅助方法：判断一个数是否是素数
    private boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    
}