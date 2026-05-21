package inheretance;
public class Employee {
    protected String name;
    protected double salary;
    protected String department;

    public Employee(String name, double salary, String department) {
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
    public static Employee findHighest(Employee[] employees){
        Employee highest = employees[0];
        for (Employee employee : employees ){
            if (employee.salary > highest.salary){
                highest = employee;
            }
        }
        return highest;
    }
//    Employee[] employees = {
//            new Developer("Kutbidin",6000,"it","java",2),
//            new Developer("Kenje",1000,"it","java",2),
//            new Manager("Joodar",3000,"it",12,2),
//    };
//    System.out.println(Employee.findHighest((employees)));
}

