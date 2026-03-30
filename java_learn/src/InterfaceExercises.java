public class InterfaceExercises {
    public static void main(String[] args) {
        System.out.println("========== 测试题目1-3 ==========");
        Shape circle = new Circle(5);
        System.out.println("圆形面积：" + circle.getArea());
        System.out.println("圆形周长：" + circle.getPerimeter());
        
        Shape rectangle = new Rectangle(4, 6);
        System.out.println("矩形面积：" + rectangle.getArea());
        System.out.println("矩形周长：" + rectangle.getPerimeter());
        
        System.out.println("\n========== 测试题目4 ==========");
        Pet dog = new Dog();
        dog.makeSound();
        dog.play();
        
        System.out.println("\n========== 测试题目5 ==========");
        Calculator.welcome();
        Calculator adder = new Adder();
        adder.printResult(10, 20);
    }
}


// ==================== 题目1：创建一个简单的接口 ====================

interface Shape {
    double getArea();
    double getPerimeter();
}


// ==================== 题目2：实现接口 - 圆形 ====================

class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}


// ==================== 题目3：实现接口 - 矩形 ====================

class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}


// ==================== 题目4：接口继承 ====================

interface Animal {
    void makeSound();
}

interface Pet extends Animal {
    void play();
}

class Dog implements Pet {
    @Override
    public void makeSound() {
        System.out.println("汪汪汪");
    }

    @Override
    public void play() {
        System.out.println("狗狗在玩球");
    }
}


// ==================== 题目5：默认方法和静态方法 ====================

interface Calculator {
    int calculate(int a, int b);

    default void printResult(int a, int b) {
        int result = calculate(a, b);
        System.out.println("计算结果：" + result);
    }

    static void welcome() {
        System.out.println("欢迎使用计算器");
    }
}

class Adder implements Calculator {
    @Override
    public int calculate(int a, int b) {
        return a + b;
    }
}
