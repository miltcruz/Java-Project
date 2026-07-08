public class Utils {
    
    /*
    1. Check if the array is null or empty. If it is, return 0
    2. Initialize a variable called sum to 0 (loop invariant)
    3. Loop through each element in the array
    4. For each element, check if the element is even
    5. If it is even, add the element to sum
    6. After the loop completes, return the sum
    */

    public static int sumOfEvens(int[] numbers) {

        if (numbers == null || numbers.length == 0) {
            return 0;
        }
        
        int sum = 0; // loop invariant
        
        //for loop
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] % 2 == 0) { // check if the number is even
                sum = sum + numbers[index]; // alternative way to add to sum
            }
        }
        
        return sum; // return the final sum
    }

    /*
    Algorithm for countOccurrences:
    1. Check if the input array is null or empty. If it is, return 0.
    2. Initialize a variable count to 0.
    3. Loop through each element in the array
    4. For each element, check if the element is equal to the target value
    5. If it is equal, increment the count by 1
    6. After the loop completes, return the count
    */
    public static int countOccurrences(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int count = 0;
        for (int num : nums) {
            if (num == target) {
                count++;
            }
        }
        return count;
    }
}
