package lesson1;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] arrayInt = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        String[] arrayWord = {"Java", "Python", "C++", "JavaScript", "Go"};

        int[] array102030 = {10, 20, 10, 30, 20, 40, 10, 20, 50};

        ArrayTrain arrayTrain = new ArrayTrain();


//        System.out.println("Сумма четных чисел = " + arrayTrain.getSum(arrayInt));

//        System.out.println("Самое длинное слово = " + arrayTrain.lengthWord(arrayWord));

//        System.out.println("Умножаем на два = " + arrayTrain.xTwoForeach(arrayInt));

//        System.out.print("Умножаем на два \"цикл Foreach\" = ");
//        arrayTrain.xTwoForeach2(arrayInt);

//        System.out.println("До " + Arrays.toString(arrayInt));
//        arrayTrain.xTwoFor(arrayInt);
//        System.out.print("Умножаем на два \"цикл For\" = " + Arrays.toString(arrayInt));

//        int[] arrayX = arrayTrain.createNewArrayXTwo(arrayInt);
//        System.out.println(Arrays.toString(arrayX));

//        arrayTrain.reverseOutPutFor(arrayInt);

        arrayTrain.howMuchNumberMeet(array102030);

    }
}
