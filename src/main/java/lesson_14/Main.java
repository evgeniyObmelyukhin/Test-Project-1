package lesson_14;

public class Main {

    public static void main(String args[]) {

        Employee[] employees = {
                new Developer("Анна", 101, 1500.0, 3),
                new Developer("Алексей", 102, 2000.0, 5),
                new Manager("Елена", 201, 2500.0, 4),
                new Manager("Сергей", 202, 3000.0, 8),
                new Director("Ольга", 301, 4000.0, 10, 20.0)
        };

        Company.printAllEmployees(employees);

        System.out.println("\nОбщая сумма всех зарплат сотрудников = " + Company.getTotalSalary(employees));

        System.out.println("\nСамый высокооплачиваемый сотрудник:");
        Company.findHighestPaid(employees).displayInfo();

    }






}
