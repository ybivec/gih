public class Developer extends Employee {
    private int overtimeHours;
    private static final double OVERTIME_RATE = 1500.0; // Фиксированная ставка за час переработки

    public Developer(String name, int age, double baseSalary, int overtimeHours) {
        super(name, age, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    public double calculateSalary() {
        // Зарплата = базовая + (переработка * ставка)
        return super.calculateSalary() + (overtimeHours * OVERTIME_RATE);
    }

    @Override
    public String getInfo() {
        return "[Разработчик] " + super.getInfo() + " | Переработка: " + overtimeHours + " ч. | ИТОГО: " + calculateSalary();
    }
}