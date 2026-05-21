package inheretance;

public class Developer extends Employee{
    private String language;
    private int level;


    public Developer(String name, double salary, String department, String language, int level) {
        super(name, salary, department);
        this.language = language;
        this.level = level;
    }

    public Developer(String name, double salary, String department) {
        super(name, salary, department);

    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return "Developer{" +
                "Name: " + name +
                "language='" + language + '\'' +
                ", level=" + level +
                '}';
    }
}
