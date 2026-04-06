public class TestShape {
    public static void main(String[] args) {
        
        System.out.println("=== 这就是多态！ ===\n");
        
        // 重点！左边都是 Shape 接口类型！
        // 右边才是具体的实现类
        Shape shape1 = new Circle(5);      // 圆形
        Shape shape2 = new Rectangle(4, 6); // 长方形
        
        System.out.println("圆形的面积：" + shape1.getArea());
        System.out.println("长方形的面积：" + shape2.getArea());
        
        System.out.println("\n=== 看到了吗？ ===");
        System.out.println("都是调用 .getArea() 方法");
        System.out.println("但是圆形和长方形的算法完全不一样！");
    }
}
