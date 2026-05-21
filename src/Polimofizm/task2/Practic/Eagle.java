package Polimofizm.task2.Practic;

public class Eagle extends Animal{


    public Eagle(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Eagle{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public void voice() {
        System.out.println("ууууу");
    }

    @Override
    public void move() {
        System.out.println("2 ног");
    }
}
