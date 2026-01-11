package Arrays.Easy;

//Taking input from user to create an array

import java.util.Scanner;
import java.util.Arrays;

public class UserInput {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of an array");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the elements in an array");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The elements in array are " + Arrays.toString(arr));
    }
}
