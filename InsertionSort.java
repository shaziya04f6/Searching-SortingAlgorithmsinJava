import java.util.*;

public class InsertionSort {
    public static int[] insertionSortAlgorithm(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int temp = array[i];
            int j = i;
            while (j > 0 && array[j - 1] > temp) {
                array[j] = array[j - 1];
                j = j - 1;
            }
            array[j] = temp;
        }
        return array;
    }

    public static void main(String args[]) {
        int[] array = { 1, 9, 0, 7, 4, 2, 10 };
        int[] result = insertionSortAlgorithm(array);
        System.out.print(Arrays.toString(result));
    }

}
