package Stream;

//Java stream program to sort the List.

import java.util.*;
import java.util.stream.Collectors;

public class SQ8 {

    public static void main(String[] args) {
        List<Integer> lis = Arrays.asList(21, 12, 4, 34, 76, 89, 5);

        List<Integer> res = lis.stream().sorted().collect(Collectors.toList());

        System.out.println(res);

    }
}
