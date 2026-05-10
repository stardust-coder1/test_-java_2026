package test5_10;

import java.util.Objects;

public class Car {
    private String brand;
    private int age;

    public Car() {
    }

    public Car(String brand, int age) {
        this.brand = brand;
        this.age = age;
    }

    /**
     * 获取
     * @return brand
     */
    public String getBrand() {
        return brand;
    }

    /**
     * 设置
     * @param brand
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return age == car.age && Objects.equals(brand, car.brand);
    }



    public String toString() {
        return "Car{brand = " + brand + ", age = " + age + "}";
    }
}
