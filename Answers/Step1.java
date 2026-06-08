package Answers;
import java.util.Arrays;

public class Step1 {
    public static void main(String[] args) {
        int[] arr = {8, 3, 4, 2};
        int start = 0; 
        int end = arr.length -1;
        swap(arr, start, end);
        System.out.println("Swap placed: " + Arrays.toString(arr));
    }
    //Learn to Swap

    /*
    TO-DO:
    Given an Integer Array "arr = {8, 3, 4, 2}", swap values of the beginning array and the ending array.
    Expected result: 
        Swap placed: [2, 3, 4, 8]
    */
    private static void swap(int[] arr, int start, int end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}
