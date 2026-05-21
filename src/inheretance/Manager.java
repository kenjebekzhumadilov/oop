package inheretance;
public class Manager extends Employee{
    private int teamSize;
    private double bonus;

    public Manager(String name, double salary, String department, int teamSize, double bonus) {
        super(name, salary, department);
        this.teamSize = teamSize;
        this.bonus = bonus;
    }

    @Override
    public double getSalary() {
        return salary + bonus;
    }

    @Override
    public String toString() {
        return "Manager{" +
                "teamSize=" + teamSize +
                ", bonus=" + bonus +
                '}';
    }
}




