interface Animal {
    void eat();
    void sleep();
}

interface Mammal {
    void breathe();
}

interface Dog extends Animal, Mammal {
    void bark();
}

class Labrador implements Dog {
    @Override
    public void eat() {
        System.out.println("Labrador is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Labrador is sleeping");
    }

    @Override
    public void breathe() {
        System.out.println("Labrador is breathing");
    }

    @Override
    public void bark() {
        System.out.println("Labrador is barking");
    }
}

interface Vehicle {
    void start();
    
    default void stop() {
        System.out.println("Vehicle is stopping");
    }
    
    static void service() {
        System.out.println("Vehicle needs service");
    }
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car is starting");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        System.out.println("=== 基本接口示例 ===");
        Dog dog = new Labrador();
        dog.eat();
        dog.sleep();
        dog.breathe();
        dog.bark();
        
        System.out.println("\n=== 默认方法和静态方法示例 ===");
        Vehicle car = new Car();
        car.start();
        car.stop();
        Vehicle.service();
    }
}
