package Polimofizm.task2.Practic;

public class Dog extends Animal{


    public Dog(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public void voice() {
        System.out.println("гав гав");
    }

    @Override
    public void move() {
        System.out.println("громко");
    }
}
