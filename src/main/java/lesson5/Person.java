package lesson5;

    public class Person {

    int age;
    static int retirementAge;

    static {
        retirementAge = 65;
        System.out.println("Static block");
    }

    Person(int age) {
        this.age = age;
        System.out.println("Constructor");
    }

    void checkAge() {
        if (age >= retirementAge) {
            System.out.println("You are old enough to retire");
        } else {
            System.out.printf("You are not old enough to retire. You else: %d\n", retirementAge - age);
        }
    }
}
