package test5_4;

public class test9 {
    //一共有20层台阶，小明也许会一次爬一个台阶，也有可能一次爬两个台阶，那么这20个台阶，小明一共有多少种爬法
    //fn1=1;
    //fn2=2;
    //fn3=3
    //fn4=5;
    //....
    public static void main(String[] args) {
        int cen=20;
        System.out.println(getSome(cen));
    }
    public static int getSome(int cen){
        if(cen == 1){
            return 1;
        }else if(cen == 2){
            return 2;
        }else{
            return getSome(cen-1)+getSome(cen-2);
        }
    }
}
