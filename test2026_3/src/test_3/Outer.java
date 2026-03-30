package test_3;

public class Outer {
    public int caluate(int a,int b,String op){
        //局部内部类：仅在caluate方法内使用的运算器
        class Operation{
            int result;
            void compute(){
                switch(op){
                    //op是有效的final变量
                    case "+":result = a+b;
                        break;
                    case "-":result = a-b;
                        break;
                }
            }
        }

        Operation operation = new Operation();
        operation.compute();
        return operation.result;
    }

    public static void main(String[] args) {
        Outer c = new Outer();
        System.out.println(c.caluate(5, 3, "+")); // 输出：8
    }

}
