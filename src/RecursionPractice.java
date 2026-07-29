public class RecursionPractice {

    // Write a recursive method that returns the factorial of n. Use a base case for when n == 0. Use a recursive case that multiplies n * factorial(n - 1)
    public static int factorial(int number) {
        // Base case
        if (number == 0) {
            return 1;
        }

        // Recursive case
        return number * factorial(number - 1);
    }


    // Write a recursive method that returns the total sum of the array. The base case happens when index reaches the end of the array. The recursive case adds the current element to the sum of the rest: arr[index] + sumArray(arr, index + 1)
    public static int sumArray(int[] array, int index) {
        // Base case
        if (index == array.length) {
            return 0;
        }

        // Recursive case
        // array[0] = 1
        // 1 + sumArray(array, 1)
        // array[1] = 2
        // 2 + sumArray(array, 2)
        // array[2] = 3
        // 3 + sumArray(array, 3)
        // array[3] = 4
        // 4 + sumArray(array, 4)
        // array[4] = 5
        // 5 + sumArray(array, 5)
        // array[5] = 0
        // 0 + sumArray(array, 6)
        return array[index] + sumArray(array, index + 1);
    }

    // Write a recursive method that returns the nth Fibonacci number. Use base cases for n == 0 and n == 1. The recursive case should return fibonacci(n - 1) + fibonacci(n - 2)
    public static int fibonacci(int n) {
        // Base case
        if (n == 0) {
            return 0; // fibonacci(0) = 0
        } else if (n == 1) {
            return 1; //fibonacci(1) = 1
        }

        // Recursive case
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int num = 5;
        int result = factorial(num);
        System.out.println("Factorial of " + num + " is: " + result);


        int[] arr = {2, 4, 6, 8};
        int sum = sumArray(arr, 0);
        System.out.println("Sum of array elements is: " + sum);

        int fib = fibonacci(7);
        System.out.println("Fibonacci of 7 is: " + fib);
    }
}
