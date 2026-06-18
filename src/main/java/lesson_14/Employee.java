package lesson_14;

public abstract class Employee {
    private String name; //имя сотрудника
    private final int id; //уникальный идентификатор
    private double baseSalary; //базовая зарплата

    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;

    }

    public abstract double calculateSalary(); //расчёт итоговой зарплаты

    public abstract String getRole(); //возвращает должность сотрудника

    public void displayInfo() {
        System.out.println("ID: " + id + ", Имя: " + name + ", Роль: " + getRole() + ", Зарплата: " + calculateSalary());
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
}
