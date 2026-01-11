package Stream;

//Java stream problem to remove duplicates and print distinct elements.

import java.util.*;
import java.util.stream.Collectors;

public class SQ7 {

    public static void main(String[] args) {
        List<Integer> lis = Arrays.asList(1, 1, 2, 2, 5, 3, 3, 4, 4, 6, 78);

        List<Integer> ans = lis.stream().distinct().collect(Collectors.toList());

        ans.forEach(System.out::println);


    }
}
