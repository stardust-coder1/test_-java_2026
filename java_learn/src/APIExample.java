interface Calculator {
    int add(int a, int b);
    int subtract(int a, int b);
    int multiply(int a, int b);
    int divide(int a, int b);
}

class SimpleCalculator implements Calculator {
    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public int subtract(int a, int b) {
        return a - b;
    }

    @Override
    public int multiply(int a, int b) {
        return a * b;
    }

    @Override
    public int divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero");
            return 0;
        }
        return a / b;
    }
}

public class APIExample {
    public static void main(String[] args) {
        System.out.println("=== API 示例 ===");
        System.out.println("这是一个计算器API");
        System.out.println("你只需要知道怎么用，不需要知道内部怎么实现\n");

        Calculator calculator = new SimpleCalculator();
        
        int result1 = calculator.add(10, 5);
        System.out.println("10 + 5 = " + result1);
        
        int result2 = calculator.subtract(10, 5);
        System.out.println("10 - 5 = " + result2);
        
        int result3 = calculator.multiply(10, 5);
        System.out.println("10 × 5 = " + result3);
        
        int result4 = calculator.divide(10, 5);
        System.out.println("10 ÷ 5 = " + result4);
        
        System.out.println("\n📝 解释：");
        System.out.println("Calculator 接口就是一个API");
        System.out.println("它告诉你有哪些方法，但不告诉你怎么实现");
        System.out.println("你只需要调用方法，不需要知道内部细节");
    }
}
