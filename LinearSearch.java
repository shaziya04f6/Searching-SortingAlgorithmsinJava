public class LinearSearch {
    public static String linearSearchAlgorithm(int[] array, int element) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == element) {
                return "Element found at index position : " + i;
            }
        }
        return " Element not found";
    }

    public static void main(String args[]) {
        int[] array = { 10, 8, 9, 11, 16, 5 };
        int element = 2;
        System.out.print(linearSearchAlgorithm(array, element));

    }

}
