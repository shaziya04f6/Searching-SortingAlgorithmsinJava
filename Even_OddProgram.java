import java.util.*;

public class Even_OddProgram {
    public List<Integer> evenNumbers(int[] arr) {
        List<Integer> ls = new ArrayList<>();
        List<Integer> ls1 = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                ls.add(arr[i]);
            } else {
                ls1.add(arr[i]);
            }
        }
        return ls;
    }

    public static void main(String args[]) {
        int[] arr = { 22, 10, 4, 8, 9, 99 };
        Even_OddProgram eop = new Even_OddProgram();
        System.out.print(eop.evenNumbers(arr));

    }
}