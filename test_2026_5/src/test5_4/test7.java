package test5_4;

public class test7 {
    // 斐波那契数列
    public static void main(String[] args) {
        //递归方法
        //Fn(12)=Fn(11)+Fn(10);
        //Fn(11)=Fn(10)+Fn(9);
        //......
        //Fn(2)=Fn(1)+Fn(0);
        int month=11;
        System.out.println(getSome(11));
    }
    public static int getSome(int month){
        if(month ==0||month ==1 ){
            return 1;
        }else{
            return getSome(month-1)+getSome(month-2);
        }
    }
}
