package test_3;
//static关键字的学习
public class test3_22_1 {
    public static void main(String[] args) {
        //静态变量调用
        System.out.println(Phone.brand);
        Phone p1 = new Phone();
        p1.color="黑色";
        p1.brand = "apple";//修改静态变量
        Phone p2= new Phone();
        System.out.println(p2.brand);
        //静态方法调用
        int sum = MathTool.add(3,5);
        System.out.println(sum);

    }
}
