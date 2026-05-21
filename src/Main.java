import Polimofizm.task2.Practic.*;
import Polimofizm.task2.Practic.Dog;

void main(String[] args) {
    Animal[] animals = {new Cat("tom"),
    new Dog("nemis"),
    new Cow("uy"),
    new Eagle("orel")};

    for (Animal animal : animals){
        System.out.println(animal);
        animal.voice();
        animal.move();
    }
}
