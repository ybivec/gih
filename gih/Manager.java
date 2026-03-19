public class Manager extends Employee {
    private double bonus;

    public Manager(String name, int age, double baseSalary, double bonus) {
        super(name, age, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + bonus;
    }

    @Override
    public String getInfo() {
        return "[Менеджер] " + super.getInfo() + " | Премия: " + bonus + " | ИТОГО: " + calculateSalary();
    }
}