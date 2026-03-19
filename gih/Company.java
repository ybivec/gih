public class Company {
    private Employee[] employees;
    private int count;

    public Company(int capacity) {
        employees = new Employee[capacity];
        count = 0;
    }

    public void addEmployee(Employee emp) {
        if (count < employees.length) {
            employees[count] = emp;
            count++;
        } else {
            System.out.println("Ошибка: штат компании заполнен!");
        }
    }

    public void printAllEmployees() {
        for (int i = 0; i < count; i++) {
            System.out.println(employees[i].getInfo());
        }
    }

    public double calculateTotalSalary() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += employees[i].calculateSalary();
        }
        return total;
    }

    public Employee findTopEarner() {
        if (count == 0) return null;
        
        Employee top = employees[0];
        for (int i = 1; i < count; i++) {
            if (employees[i].calculateSalary() > top.calculateSalary()) {
                top = employees[i];
            }
        }
        return top;
    }
}