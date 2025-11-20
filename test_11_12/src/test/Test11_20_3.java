package test;

public class Test11_20_3 {
    public static void main(String[] args) {

        int n = 1000;
        for(int i=100;i<1000;i++)
        {
            if(i ==(int)(Math.pow(i%10,3)+Math.pow(i/10%10,3)+Math.pow(i/100,3)))
                System.out.println(i);
        }
    }
}
