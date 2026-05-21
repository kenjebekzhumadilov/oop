package oop;

import java.util.Scanner;

public class Car {

//    /// 1 вариант
//    Scanner scanner = new Scanner(System.in);
//    System.out.println("Машинанын маркасы:");
//
//    String brand = scanner.nextLine();
//    System.out.println("Тусун жаз");
//    String color = scanner.nextLine();
//    Scanner scanner1 = new Scanner(System.in);
//    System.out.println("жылын жаз");
//    int year = scanner.nextInt();
//    System.out.println("Скорасть");
//    int speed = scanner.nextInt();
//    /// 2 вариант
//    Car car = new Car();
//    car.setBrand(brand);
//    car.setYear(year);
//    car.setColor(color);
//    car.setSpeed(speed);
//    car.getBrand();
//    car.getColor();
//    car.getYear();
//    car.getSpeed();

    private String brand;
    private int year;
    private String color;
    private int speed;

    public void setBrand(String brand){
        this.brand = brand;
    }
    public String getBrand(){
        return brand;
    }
    public void setYear(int year){
        this.year = year;
    }
    public int getYear(){
        return year;
    }
    public void setColor(String color){
        this.color = color;
    }
    public String getColor(){
        return color;
    }
    public void setSpeed(int speed){
        this.speed = speed;
    }
    public int getSpeed(){
        return speed;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                ", speed=" + speed +
                '}';
    }
}
