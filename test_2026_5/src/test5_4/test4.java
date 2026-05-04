package test5_4;

public class test4 {
    //练习题 2（有参无返回值）
    //要求
    //定义函数式接口 SayHello
    //接口抽象方法：void hello(String name)
    //用 Lambda 实现，传入名字 小明
    //运行打印：你好：小明
    public static void main(String[] args) {
        SayHello s1 = new SayHello() {
            @Override
            public void Hello(String name) {
                System.out.println("你好："+name);

            }
        };
        s1.Hello("小明");
    }
}
