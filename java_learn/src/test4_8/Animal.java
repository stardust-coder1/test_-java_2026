package test4_8;

public abstract class Animal {
    protected String name;//mingzi 
    //构造方法
    public Animal(String name){
        this.name = name;
    }
    //抽象方法：吃东西
    public abstract void eat();
    public void sleep(){
        System.out.println(name+"在睡觉");
    }

    
}
