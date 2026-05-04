package test5_4;

public class test2 {
    public static void main(String[] args) {

                // 匿名内部类（麻烦版）
                MyInterface obj = new MyInterface() {
                    @Override
                    public void test() {
                        System.out.println("我是匿名内部类");
                    }
                };

                obj.test();
            }
        }

  
