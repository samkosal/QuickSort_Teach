package Answers;
import java.util.Arrays;

public class Step3 {
    public static void main(String[] args) {
        int[] array = {8, 2, 5, 3, 9, 4, 7, 6, 1};

        quickSort(array, 0, array.length -1);
        System.out.println("Quick Sorted!: " + Arrays.toString(array));
    }
    /*
    Now implementing recursion
    // In summary Quicksort is just: partition → sort left → sort right.
    // Using partition method as a helper, call partition to get pivot value
    // and then recursively call Quicksort from left to right.

    Executing the code should get you:
    Quick Sorted!: [1, 2, 3, 5, 4, 7, 6, 8, 9]
    */
    private static void quickSort(int[] array, int start, int end) {

        if (end <= start) return; //base case

        //TODO:

        //first partition, call partition to grab the pivot value (The pivot value is what split the numbers).
        int pivot = partition(array, start, end);
        // recursively call quickSort: start to pivot - 1. (left)
        quickSort(array, start, pivot - 1);
        // recursively call quickSort: pivot - 1 to end. (right)
        quickSort(array, pivot + 1, end);

    }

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
