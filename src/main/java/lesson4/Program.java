package lesson4;

import org.w3c.dom.ls.LSOutput;

public class Program {

    public static void main(String[] args) {

        Time time = new Time();

        System.out.println(time.asString(25));
        System.out.println(time.asString(13));
        System.out.println(time.asString(10));
        System.out.println(time.asString(-1));

        time.printClock(25);
        time.printClock(13);
        time.printClock(10);
        time.printClock(-1);

    }
}
