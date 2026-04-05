package test4_5;
public class Cat implements Animal {
    @Override
    public void eat() {
        System.out.println("小猫在吃鱼");
    }
    
    @Override
    public void sleep() {
        System.out.println("小猫在打呼噜睡觉");
    }
}
