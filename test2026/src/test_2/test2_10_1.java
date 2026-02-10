package test_2;
import java.util.Scanner;
public class test2_10_1 {
    public static void main(String[] args) {
        int count = 0;
        Scanner scanner = new Scanner(System.in);
        //write your code here......
        while(true){
            int num = scanner.nextInt();
            if(num>0){
                count++;
            }else{
                break;
            }
        }
        System.out.println(count);
        scanner.close();
    }
}
