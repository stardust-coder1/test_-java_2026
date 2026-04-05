package test4_5;
public class dogtest {
    public static void main(String[] args) {
        System.out.println("=== 这就是多态！ ===");
        System.out.println("都是 Animal 类型，但行为完全不同！\n");
        
        // 注意！左边都是 Animal 接口类型！
        Animal dog = new Dog();
        Animal cat = new Cat();
        
        System.out.print("狗：");
        dog.eat();
        System.out.print("狗：");
        dog.sleep();
        
        System.out.println();
        
        System.out.print("猫：");
        cat.eat();
        System.out.print("猫：");
        cat.sleep();
    }
}
