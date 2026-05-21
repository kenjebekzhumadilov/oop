package oop;

public class Animal {

//    Animal animal = new Animal();
//    animal.setName("dog");
//    animal.setAge(2);
//    animal.setSound("wow");
//
//    animal.makeSound();

    private String name;
    private int age;
    private String sound;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }
    public void setSound(String sound){
        this.sound = sound;
    }
    public void makeSound(){
        System.out.println(name +" " + "name"+" " + "soud:" +" "+ sound);
    }

}
