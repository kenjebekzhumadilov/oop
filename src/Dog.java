public class Dog {
    private String name;
    private String svet;
    private int age;

    public Dog (){}

    public Dog (String name, String svet, int age){
        this.name = name;
        this.svet = svet;
        this.age = age;
    }
    public void info(){
        System.out.println("name = " + name);
        System.out.println("svet = " + svet);
        System.out.println("age = " + age);
    }
//    Dog dog = new Dog();
//
//    Dog dog1 = new Dog("aktosh","black",5);
//
//dog1.info();
}
