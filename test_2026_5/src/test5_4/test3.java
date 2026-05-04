package test5_4;

public class test3 {
    public static void main(String[] args) {
        //练习题 1（无参无返回值）
        //要求
        //先自己定义一个函数式接口 ShowMsg
        //接口里有一个抽象方法：void show()
        //在 main 方法中，用 Lambda 表达式实现接口
        //调用 show ()，控制台输出：我学会Lambda了
        showMsg a1 = ()-> System.out.println("我学会了Lambda了");
        a1.show();

        showMsg a2 = new showMsg() {
            @Override
            public void show() {
                System.out.println("我学会了Lambda了");
            }
        };
        a2.show();
    }
}
