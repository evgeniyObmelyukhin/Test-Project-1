package lesson3;

public class Person {
    int age;
    String name = "Hob";
    int height = 170;
    int weight = 60;

    void printName() {
        System.out.printf("Name: %s\n", name);
    }

    void printAge() {
        System.out.printf("Age: %d\n", age);
    }

    void print() {
        printName();
        printAge();
    }

    void say(String message) {
        System.out.println(message);
    }

    void sumSkill(int a, int b) {
        int result = a + b;
        System.out.println("I can count, here is the result: " + result);
    }

    String sayHello() {
        return "Hello!";
    }
}
