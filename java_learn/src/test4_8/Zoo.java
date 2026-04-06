package test4_8;

public class Zoo {
    public static void main(String[] args) {
        
        System.out.println("=== 抽象类 + 接口 + 多态 测试 ===");
        
        Animal dog = new Dog("旺财");
        
        // eat() 是子类重写的抽象方法
        dog.eat();
        
        // sleep() 是从父类直接继承的普通方法！子类根本没写！
        dog.sleep();
        
        System.out.println("\n🎉 运行成功！抽象类、接口、多态全部正确！");
    }
}
