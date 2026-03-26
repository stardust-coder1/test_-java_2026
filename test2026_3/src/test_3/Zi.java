package test_3;
class Zi extends Fu {
    public Zi(){
        System.out.println("子类无参构造执行");
    }
    public Zi(String name){
        System.out.println("子类有参构造执行，name:"+name);
    }
}
