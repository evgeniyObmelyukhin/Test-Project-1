package lesson_14;

public class Manager extends Employee{

    private int teamSize;

    public Manager(String name, int id, double baseSalary, int teamSize) {
        super(name, id, baseSalary);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateSalary(){
        return getBaseSalary() + teamSize * 500;
    }

    @Override
    public String getRole(){
        return "Manager";
    }

    public int getTeamSize(){
        return teamSize;
    }

}
