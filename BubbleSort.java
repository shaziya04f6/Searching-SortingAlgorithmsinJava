import java.util.*;

public class BubbleSort {
    public static int[] bubbleSortAlgorithm(int[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        return array;
    }

    public static void main(String args[]) {
        int[] array = { 1, 9, 0, 7, 4, 2, 10 };
        int[] result = bubbleSortAlgorithm(array);
        System.out.println(Arrays.toString(result));

    }

}
