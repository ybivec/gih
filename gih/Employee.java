public class Employee {
    private String name;
    private int age;
    private double baseSalary;

    public Employee(String name, int age, double baseSalary) {
        this.name = name;
        this.age = age;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public String getInfo() {
        return "Имя: " + name + " | Возраст: " + age + " | Базовая зарплата: " + baseSalary;
    }

    protected String getName() {
        return name;
    }
}