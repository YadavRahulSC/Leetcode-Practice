package Stream;

import java.util.*;
import java.util.stream.Collectors;

/*
Given a list of words, group them by their first character.

Input: ["apple", "ant", "ball", "bat"]
Output: {a=[apple, ant], b=[ball, bat]}
 */

public class SQ2 {

    public static void main(String[] args) {
        List<String> lis = Arrays.asList("apple", "ant", "ball", "bat");


        Map<Character, List<String>> ans = lis.stream().collect(Collectors.groupingBy(n -> n.charAt(0)));

        System.out.println(ans);
    }
}
