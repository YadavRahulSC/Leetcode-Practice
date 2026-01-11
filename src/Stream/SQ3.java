package Stream;


import java.util.*;
import java.util.stream.Collectors;

public class SQ3 {

    /*
    Given a list of numbers, partition them into even and odd.

    Input: [10, 15, 20, 25]
    Output: {true=[10, 20], false=[15, 25]}
     */

    public static void main(String[] args) {
        List<Integer> li = Arrays.asList(10, 15, 20, 25);

        Map<Boolean, List<Integer>> res = li.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println(res);

    }
}
