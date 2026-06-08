import java.util.Arrays;

public class Step2 {
    public static void main(String[] args) {
        int[] arr = {8, 2, 4, 7, 1, 3, 9, 6, 5};
        partition(arr, 0, arr.length - 1);
        System.out.println("Pivot placed: " + Arrays.toString(arr));
    }
    
    /* 
    TO-DO:
    Given an integer array arr and two indices low and high, implement the function partition
    that chooses the element at index high as a pivot, rearranges the elements between indices low and high.
    Return the pivoted index value, and modify the int[] arr.
    

    
    Example:
    Input: arr = [8,2,4,7,1,3,9,6,5], low = 0, high = 8
    output: arr = [2,4,1,3, 5 ,7,9,6,8], pivot index = 4
    */
    private static int partition(int[] arr, int low, int high) {
        // define your pivot(last index value)
        // define your i counter
        

        // loop through each element via for-i loop using j counter
            // if current j value is less than pivot.
                //increment i
                //swap between i and j
        

        //swap i + 1 and pivot value.
        //return i
        return 0;
    }
}
