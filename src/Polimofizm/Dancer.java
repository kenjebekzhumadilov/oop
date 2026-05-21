package Polimofizm;

public class Dancer extends Person{
    private String name;
    private int age;

    public Dancer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void walk(){
        System.out.println("Kutbidin");
    }
    @Override
    public String toString() {
        return "Dancer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

}
