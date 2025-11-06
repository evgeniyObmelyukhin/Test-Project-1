package lesson1;

public class VariablesAndConstants {
    public static void main(String[] args) {
        //method_1();
        //method_2();
        //method_3();
        //method_4();
        //method_5();
        //method_6();
        //method_7();
        //method_8();
    }

    public static void method_1() {
        byte x;
        x = 1;
        System.out.println(x);
    }

    public static void method_2() {
        short y = -2;
        System.out.println(y);

        long k = 2001001001001L;
        System.out.println(k);

        char ch1 = '\u0200';
        System.out.println(ch1);

        char ch2 = 20002;
        System.out.println(ch2);
    }

    public static void method_3() {
        int c, d;
        c = 3_404_401;
        d = 4;
        System.out.println(c);
        System.out.println(d);
    }

    public static void method_4() {
        long v = 5_000_000, n = -6_000_000;
        System.out.println(v);
        System.out.println(n);
    }

    public static void method_5() {
        float w = 2.45f;
        System.out.println(w);
        w = 5.67f;
        System.out.println(w);
    }

    public static void method_6() {
        var in = 8;
        System.out.println(in);
        var st = "Hello";
        System.out.println(st);
        var bool = true;
        System.out.println(bool);
        var flo = 3.14f;
        System.out.println(flo);
        var dob = 3.14d;
        System.out.println(dob);
        var ch = 'G';
        System.out.println(ch);
    }

    public static void method_7() {
        final String str = "Start";
        System.out.println(str);
    }

    public static void method_8() {
        String text = "Вот мысль, которой весь я предан,\n"+
                "Итог всего, что ум скопил.\n"+
                "Лишь тот, кем бой за жизнь изведан,\n"+
                "Жизнь и свободу заслужил.";
        System.out.println(text);

        String text2 = """
                Вот мысль, которой весь я предан,
                Итог всего, что ум скопил.
                Лишь тот, кем бой за жизнь изведан,
                Жизнь и свободу заслужил.
                """;
        System.out.println(text);
    }
}
