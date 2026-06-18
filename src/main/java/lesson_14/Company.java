package lesson_14;

public class Company {

    public static void printAllEmployees(Employee[] employees) { //принимает массив сотрудников и выводит информацию о каждом (используя метод displayInfo())
        System.out.println("=== Все сотрудники ===");

        for (Employee e : employees) {
            e.displayInfo();
        }

    }

    public static double getTotalSalary(Employee[] employees) { //возвращает общую сумму зарплат всех сотрудников

        double sum = 0;

        for (Employee e : employees) {
            sum += e.calculateSalary();
        }

        return sum;
    }

    public static Employee findHighestPaid(Employee[] employees) { //возвращает сотрудника с самой высокой зарплатой

        Employee better = employees[0];

        for (int i = 1; i < employees.length; i++) {

            if (employees[i].calculateSalary() > better.calculateSalary()) {
                better = employees[i];
            }
        }
        return better;
    }


}
