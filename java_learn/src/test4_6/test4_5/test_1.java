import Shape;
import changfangxing;

package test4_5;
public class test_1 {
    public static void main(String[] args) {
        int a = 5;
        Shape a1 = new circle(a);
        System.out.println(a1.getArea());
        System.out.println(a1.getPerimeter());
        int b = 2;
        int c = 6;
        Shape a2 = new changfangxing(b,c);
        System.out.println(a2.getArea());
        System.out.println(a2.getPerimeter());


        
    }
    
}
