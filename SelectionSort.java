import java.util.*;

public class SelectionSort {
    public static int[] selectionSortAlgorithm(int[] array) {
        for (int i = 0; i < array.length; i++) {
            int modify = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[modify] > array[j]) {
                    modify = j;
                }

            }
            int temp = array[i];
            array[i] = array[modify];
            array[modify] = temp;

        }
        return array;
    }

    public static void main(String args[]) {
        int[] array = { 1, 9, 0, 7, 4, 2, 10 };
        int[] result = selectionSortAlgorithm(array);
        System.out.println(Arrays.toString(result));
    }

}
