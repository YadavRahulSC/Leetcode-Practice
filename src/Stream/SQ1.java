package Stream;

import java.util.*;

/*
Given a list of integers, create a new list that contains square of even numbers only.

Input: [1, 2, 3, 4, 5, 6]
Output: [4, 16, 36]
 */
public class SQ1 {

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);

        arr.stream().filter(n -> n % 2 == 0).map(n -> n * n).forEach(System.out::println);

    }
}
