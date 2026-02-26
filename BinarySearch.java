public class BinarySearch {
    public static String binarySearchAlgorithm(int[] array, int element) {
        int li = 0;
        int hi = array.length - 1;
        int mid = (hi + li) / 2;
        while (li < hi) {
            for (int i = 0; i < array.length; i++) {
                if (element == array[mid]) {
                    return "Element found at index :" + mid;
                } else if (element < array[mid]) {
                    hi = mid - 1;
                } else {
                    li = mid + 1;
                }
            }
            mid = (hi + li) / 2;
        }
        return "Element not found";

    }

    public static void main(String args[]) {
        int[] array = { 1, 8, 9, 10, 16, 19 };
        int element = 16;
        System.out.print(binarySearchAlgorithm(array, element));

    }
}
