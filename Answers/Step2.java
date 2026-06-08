package Answers;
import java.util.Arrays;

public class Step2 {
    public static void main(String[] args) {
        int[] arr = {8, 2, 4, 7, 1, 3, 9, 6, 5};
        partition(arr, 0, arr.length - 1);
        System.out.println("Pivot placed: " + Arrays.toString(arr));
    }
    /* 
    TO-DO:
    Given an integer array arr and two indices start and end, implement the function partition
    that chooses the element at index end as a pivot, rearranges the elements between indices start and end
    
    Example:
    Input: arr = [8,2,4,7,1,3,9,6,5], start = 0, end = 8
    output: arr = [2,4,1,3, 5 ,7,9,6,8]
    */
    private static int partition(int[] array, int start, int end) {
        // define your pivot(last index value)
        // define your i counter
        int pivot = array[end];
        int i = start - 1;

        // loop through each element via for-i loop using j counter
            // if current j value is less than pivot.
                //increment i
                //swap between i and j
        for (int j = start; j < end; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        //swap i + 1 and pivot value.
        int temp = array[i + 1];
        array[i + 1] = array[end];
        array[end] = temp;

        return i;
    }
}
