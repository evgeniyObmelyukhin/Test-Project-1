package lesson_14;

public final class Director extends Manager {

    private double bonus; //годовой бонус в процентах (например, 20 → 20%)

    public Director(String name, int id, double baseSalary, int teamSize, double bonus) {
        super(name, id, baseSalary, teamSize);
        this.bonus = bonus;

    }

    @Override
    public double calculateSalary() {
        return (getBaseSalary() + getTeamSize() * 500) * (1 + bonus / 100);
    }

    @Override
    public String getRole(){
        return "Director";
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + getId() + ", Имя: " + getName() + ", Роль: " + getRole() + ", Зарплата: " + calculateSalary() + ", Бонус: " + bonus + "%");
    }
}
