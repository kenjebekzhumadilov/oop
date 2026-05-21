package Polimofizm;

public class Programmer extends Person {
    private String name;
    private int age;

    public Programmer(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public void walk(){
        System.out.println("Kenje");
    }
    @Override
    public String toString() {
        return "Programmer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
