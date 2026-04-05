package test4_5;
public class Dog implements Animal{
    @Override
    public void eat(){
        System.out.println("小狗在吃骨头");
    }
    @Override
    public void sleep(){
        System.out.println("小狗在睡觉");
    }
}
