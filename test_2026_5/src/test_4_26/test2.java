package test_4_26;
import java.util.Scanner;
import java.util.Calendar;
public class test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入年 月：");
        int year = sc.nextInt();
        int month = sc.nextInt();
        Calendar cal = Calendar.getInstance();
        cal.set(year,month - 1,1);
        int totalDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        System.out.println(year+"年"+month+"月共有："+totalDay+"天");
    }
}
