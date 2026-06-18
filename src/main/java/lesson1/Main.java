package lesson1;

public class Main {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        String[] arrayWord = {"Java", "Python", "C++", "JavaScript", "Go"};

        ArrayTrain arrayTrain = new ArrayTrain();


        //System.out.println("Сумма четных чисел = " + arrayTrain.getSum(array));

        System.out.println("Самое длинное слово = " + arrayTrain.lengthWord(arrayWord));
    }
}
