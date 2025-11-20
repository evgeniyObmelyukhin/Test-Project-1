package lesson5;

public class Program {

    public static void main(String[] args) {

        double radius = 60;
        System.out.printf("Radius = %f \n", radius);
        System.out.printf("Area = %f \n", Math.PI * radius);


        Person person = new Person(39);
        person.checkAge();

        System.out.println(Person.retirementAge);

        Person.retirementAge = 100;
        person.checkAge();


    }


}
