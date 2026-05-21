package Polimofizm.task2.Practic;

public class Cow extends Animal{


    public Cow(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Cow{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public void voice() {
        System.out.println("муу муу");
    }

    @Override
    public void move() {
        System.out.println("4 ");
    }
}
