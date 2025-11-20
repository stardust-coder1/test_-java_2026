package test;
import java.util.Scanner;
public class Test10_20_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = 0;
        n = scan.nextInt();
        for(int i = 1;i<=n;i++)
        {
            for(int j =1;j<=n;j++)
            {
                if(i == j||j == n-i+1)
                    System.out.printf("*");
                else
                    System.out.printf(" ");
            }
            System.out.printf("\n");
        }
    }
}
