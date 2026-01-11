package Stream;

import java.util.*;

/*
Find the product of all numbers in a list using reduce().


Input: [2, 3, 4]
Output: 24
 */

public class SQ4 {

    public static void main(String[] args) {
        List<Integer> lis = Arrays.asList(2, 3, 4);

        int res = lis.stream().reduce(1, (a, b) -> a * b);

        System.out.println(res);
    }
}
