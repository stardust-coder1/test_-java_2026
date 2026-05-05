package test5_4;

public class test8 {
    //猴子吃桃子，第一天猴子吃了一半桃子，并且多吃了一个。接下来的每天都吃当前剩下的一半
    // ，然后再多吃一个，第十天的时候还没有吃，就发现只剩下一个桃子了，请问最初总共多少桃子
    //用递归算法
    //Fn（10)=1;
    //Fn(9)=(Fn(10)+1)*2;
    //fn(8)=(fn(9)+1)*2;
    //......
    //fn(1)= (fn(2)+1)*2;
    public static void main(String[] args) {
        int day = 1;
        System.out.println(getSome(day));

    }
    public static int getSome(int day){
        if(day == 10){
            return 1;
        }else{
            return (getSome(day+1)+1)*2;
        }

    }
}
