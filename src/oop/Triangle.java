package oop;

public class Triangle {
    public double a;
    public double b;
    public double c;

    public void area() {
        double sum = (a + b + c) / 2;
        double ayant = Math.sqrt(sum * (sum - a) * (sum - b) * (sum - c));
        System.out.println("ayant = " + ayant);
    }
}
