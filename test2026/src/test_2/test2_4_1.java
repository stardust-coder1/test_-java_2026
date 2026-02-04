import java.util.Scanner;

// 类名与文件名完全一致：test2_4_1
public class test2_4_1 {

    public static void main(String[] args) {
        // 创建Scanner对象读取控制台输入
        Scanner scanner = new Scanner(System.in);

        // 循环读取整数对，直到输入非整数结束
        while (scanner.hasNextInt()) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            // 创建Data对象封装两个整数
            Data data = new Data(x, y);

            // 计算并输出两数之和
            System.out.println("输入的两个数之和为：" + (data.getX() + data.getY()));
        }

        // 关闭Scanner，释放IO资源
        scanner.close();
    }

}

// 配套的Data类（与主类同文件）
class Data {
    // 私有成员变量，封装整数x和y
    private int x;
    private int y;

    // 公共构造方法，给成员变量赋值（this区分参数和成员变量）
    public Data(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // 获取x的getter方法（外部访问私有变量的唯一方式）
    public int getX() {
        return x;
    }

    // 获取y的getter方法
    public int getY() {
        return y;
    }
}