package lesson1;

public class ArrayTrain {


    public int getSum(int[] array) {

        int sum = 0;
        for (int i = 0; i < array.length; i++) {

            if (array[i] % 2 == 0) {

                sum += array[i];

            }
        }

        return sum;
    }

    public String lengthWord(String[] array) {

        String word = "";

        for (String e : array) {


            if (e.length() > word.length()) {
                word = e;
            }


        }
        return word;
    }

}
