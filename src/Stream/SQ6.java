package Stream;

//Java stream program to find maximum number.

import java.util.*;

public class SQ6 {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(11, 2222, 13, 41, 15);

        int max = arr.stream().max(Integer::compare).get();

        System.out.println("The maximum found through stream is " + max);
    }
}
