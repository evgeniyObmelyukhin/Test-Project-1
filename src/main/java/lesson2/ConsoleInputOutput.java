package lesson2;

public class ConsoleInputOutput {
    public static void main(String[] args) {
        //method_1();
        method_2();
    }

    public static void method_1() {
        System.out.print("Hello");
        System.out.println(" World");
        System.out.print("!!!");
    }

    public static void method_2() {
        int x = 2;
        int y = 5;

        System.out.println("x = " + x + "; y = " + y + ";");

        System.out.printf("x = %d; y = %d;\n",x ,y);

        System.out.printf("x = %x; y = %x;\n",x ,y);
    }

}
