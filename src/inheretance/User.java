package inheretance;

public class User {
    private String name;
    private int age;
    static int count = 0;

    public User(String name, int age){
        this.name = name;
        this.age = age;

        count++;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", count='" + count + '\'' +
                '}';
    }

//    User user = new User("Aziz",30);
//    User user1 = new User("Kenje",26);
//
//    System.out.println("user = " + user);
//    System.out.println("user1 = " + user1);
//
//    user.toString();
//    user1.toString();
}
