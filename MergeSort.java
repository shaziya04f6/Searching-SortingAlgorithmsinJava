import java.util.*;

public class MergeSort {
    public static void mergeSortAlgorithm(int[] array, int l, int h) {
        if (l < h) {
            int m = l + (h - l) / 2;
            mergeSortAlgorithm(array, l, m);
            mergeSortAlgorithm(array, m + 1, h);
            mergeSort(array, l, m, h);

        }

    }

    public static void mergeSort(int[] array, int l, int m, int h) {
        int n1 = m - l + 1;
        int n2 = h - m;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) {
            L[i] = array[l + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = array[m + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            array[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            array[k] = R[j];
            j++;
            k++;
        }
    }

    public static void main(String args[]) {
        int[] array = { 1, 9, 0, 7, 4, 2, 10 };
        System.out.println("Before sorting the array order is :" + Arrays.toString(array));
        mergeSortAlgorithm(array, 0, array.length - 1);
        System.out.print(Arrays.toString(array));
    }
}
