package test3_29;

public class Outer {
    private String msg = "Hello,Inner Class!";
    public class Inner{
        public void printMsg(){
            System.out.println(msg);
        }
    }

    public static void main(String[] args) {
        Outer o = new Outer();
        Outer.Inner inner = o.new Inner();
        inner.printMsg();
    }
}
