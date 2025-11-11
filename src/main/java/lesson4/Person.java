package lesson4;

public class Person {

    String name;
    int age;

    /*начало блока инициализатора*/ {
        name = "Ivan";
        age = 25;
    }

    /*конец блока инициализатора*/
    Person() {
    }

    Person(String user) {
        System.out.println("Constructor-2 type \"name = user\"");
        name = user;
        age = 14;
    }

    Person(int age) {
        this("Tugan", age);
        System.out.println("Constructor-3 type \"this(\'Tugan\', age)\"");
    }

    Person(String name, int age) {
        System.out.println("Constructor-4 type \"this.name = name\"");
        this.name = name;
        this.age = age;
    }

    void print() {
        System.out.printf("Method Name: %s;  Age: %d\n", name, age);
    }

}
