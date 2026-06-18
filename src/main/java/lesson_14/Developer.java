package lesson_14;

public class Developer extends Employee {

    private int experienceYears;

    public Developer(String name, int id, double baseSalary, int experienceYears) {
        super(name, id, baseSalary);
        this.experienceYears = experienceYears;
    }

    @Override
    public double calculateSalary() {

        return getBaseSalary() * (1 + experienceYears * 0.1);
    }

    @Override
    public String getRole() {

        return "Developer";
    }

}
