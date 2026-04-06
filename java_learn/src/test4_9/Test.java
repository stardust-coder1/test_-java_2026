package test4_9;
public class Test {
    public static void main(String[] args) {
        
        System.out.println("=== 多态演示开始 ===");
        
        // 多态核心：左边都是 Animal 接口类型
        // 右边才是具体是什么动物
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        
        System.out.print("狗叫：");
        a1.makeSound();   // 同一个方法调用
        
        System.out.print("猫叫：");
        a2.makeSound();   // 同一个方法调用，不同的结果！
        
        System.out.println("\n=== 这就是多态！ ===");
        System.out.println("都是调用 makeSound() 方法");
        System.out.println("但狗和猫的行为完全不一样！");
    }
}
