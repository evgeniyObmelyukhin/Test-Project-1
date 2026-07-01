package lesson1;

public class ArrayTrain {

    //Сумма четных чисел
    public int getSum(int[] array) {

        int sum = 0;
        for (int i = 0; i < array.length; i++) {

            if (array[i] % 2 == 0) {

                sum += array[i];

            }
        }

        return sum;
    }

    //Самое длинное слово
    public String lengthWord(String[] array) {

        String word = "";

        for (String e : array) {


            if (e.length() > word.length()) {
                word = e;
            }


        }
        return word;
    }

    //Умножение на 2
    public int xTwoForeach(int[] array) {

        int x = 0;

        for (int e : array) {
            x = e * 2;

        }


        return x;
    }

    public void xTwoForeach2(int[] array) {


        for (int e : array) {
            int x = e * 2;
            System.out.print(" " + x + " ");
        }

    }

    public void xTwoFor(int[] array) {

        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * 2;

        }

    }

    public int[] createNewArrayXTwo(int[] array) {
        int[] arrayTwo = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            arrayTwo[i] = array[i] * 2;
        }
        return arrayTwo;
    }

    //Обратный вывод
    public void reverseOutPutFor(int[] array) {
        for (int i = array.length - 1; i >= 0 ; i--) {
            System.out.print("[ " + array[i] + " " + "]");
        }
    }

    //Подсчёт вхождений
    public void howMuchNumberMeet(int[] array) {

        int count10 = 0;
        int count20 = 0;
        int count30 = 0;

        for (int i = 0; i < array.length; i++) {

            if(array[i] == 10) {
                count10++;
            } else if(array[i] == 20) {
                count20++;
            } else if(array[i] == 30) {
                count30++;
            }

        }

        System.out.println("Число 10 встречается " + count10 + " раз(а)");
        System.out.println("Число 20 встречается " + count20 + " раз(а)");
        System.out.println("Число 30 встречается " + count30 + " раз(а)");
    }


}
