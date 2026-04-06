package test4_8;

public class Dog extends Animal implements CanSwim, CanRun {
    public Dog(String name){
        super(name);
    }
    @Override
    public void eat(){
        System.out.println(name+"在吃骨头");
    }
    @Override
    public void swim(){
        System.out.println(name+"在狗刨游泳");
    }
    @Override
    public void run(){
        System.out.println(name+"在奔跑");
    }
    
}
