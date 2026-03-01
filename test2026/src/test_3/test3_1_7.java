package test_3;
class student{
    String name;
    int age;
    int score;
    void messge(){
        System.out.println("显示信息");
    }
}
public class test3_1_7 {

    public static void main(String[] args) {
    student s1 = new student();
    s1.name = "小明";
    s1.age =20;
    s1.messge();
    System.out.println(s1.name);
    System.out.println(s1.age);

    }
}
