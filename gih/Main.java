public class Main {
    public static void main(String[] args) {
        Company company = new Company(10);

        Employee dev1 = new Developer("Алексей", 28, 120000, 15);
        Employee dev2 = new Developer("Мария", 25, 110000, 5);
        Employee man1 = new Manager("Иван", 45, 150000, 50000);
        Employee man2 = new Manager("Елена", 38, 140000, 30000);
        Employee baseEmp = new Employee("Олег (Стажер)", 20, 50000);

        company.addEmployee(dev1);
        company.addEmployee(dev2);
        company.addEmployee(man1);
        company.addEmployee(man2);
        company.addEmployee(baseEmp);

        System.out.println("--- Список всех сотрудников ---");
        company.printAllEmployees();

        System.out.println("\n--- Финансы ---");
        System.out.println("Общий фонд заработной платы: " + company.calculateTotalSalary() + " руб.");

        System.out.println("\n--- Самый высокооплачиваемый сотрудник ---");
        Employee top = company.findTopEarner();
        if (top != null) {
            System.out.println(top.getInfo());
        }
    }
}