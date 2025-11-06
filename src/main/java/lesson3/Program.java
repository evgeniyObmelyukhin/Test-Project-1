package lesson3;

public class Program {
    public static void main(String[] args) {

        Calcualtor calc = new Calcualtor();

        int result = calc.sumAandB(12, 11);
        System.out.println(result);

        System.out.println(calc.sumAandB(2, 4));


//        Person say = new Person();
//
//        System.out.println(say.sayHello());
//        String phrase = say.sayHello();
//        System.out.println(phrase);


//        Person dad = new Person();
//        dad.age = 22;
//        System.out.printf("dad.age in main (before twice): %d\n", dad.age);
//
//        dad.print();
//        dad.say("Hello, my height = " + dad.height);
//        dad.say("Hello, my weight = " + dad.weight);
//        dad.sumSkill( + 45, 26);
//
//        int num = 22;
//        Calcualtor calc = new Calcualtor();
//        calc.sum("Сумма = ", 45, 26);
//        calc.twice(num);
//        System.out.printf("num in main (after twice): %d\n", num);
//        calc.twice2(dad);
//        System.out.printf("dad.age in main (after twice2): %d\n", dad.age);


    }
}
