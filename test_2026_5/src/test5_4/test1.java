// 1. 先定义一个接口（只写一次）
@FunctionalInterface
interface MyTask {
    void doWork();
}

public class test1 {
    public static void main(String[] args) {
        // 2. 用匿名内部类实现这个接口
        MyTask task = new MyTask() {
            @Override
            public void doWork() {
                System.out.println("今天学习自定义接口的匿名内部类");
            }
        };

        // 调用方法
        task.doWork();
    }
}