package test3_22;

public class student1 extends Person {
    //子类新增属性
    String studentId;
    //新增子类方法
    public void study(){
        System.out.println(name+ "(学号:"+studentId+")在学习");

    }
}
