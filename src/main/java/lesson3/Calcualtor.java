package lesson3;

public class Calcualtor {

    void sum(String message, int... nums) {
        System.out.print(message);
        int result = 0;
        for (int n : nums) {
            result += n;
        }
        System.out.println(result);
    }

    void twice(int n) {
        n = n + n;
        System.out.printf("n in twice: %d\n", n);
    }

    void twice2(Person p) {
        p.age = p.age + p.age;
        System.out.printf("p.age in twice: %d\n", p.age);

    }

    int sumAandB(int a, int b) {
        return a + b;
    }
}
