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
        // recursively call quickSort: start to pivot - 1. (left)
        // recursively call quickSort: pivot - 1 to end. (right)
        

    }

    private static int partition(int[] array, int start, int end) {

        // INSERT CODE FROM STEP2
        return 0;

    }
}
