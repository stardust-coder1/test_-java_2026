package test4_8;
public  class Rabbit extends Animal implements Runnable{
    public Rabbit(String name){
        super(name);
    }
    @Override
    public void eat(){
        System.out.println(name+"吃胡萝卜");
    }
    @Override
    public void run(){
        System.out.println(name+"在奔跑");  
        }
    }
