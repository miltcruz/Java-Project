import java.util.ArrayList;

public class ArraysArrayList {

    public static void ArrayExample() {
        int[] numbers = { 1, 2, 3, 4, 5 };
        System.out.println("Array elements for loop:");
        // for loop
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        System.out.println("Array elements foreach loop:");
        // foreach loop
        for (int number : numbers) {
            System.out.println(number);
        }

        // This is cause an error: numbers[numbers.length] = 10;
        System.out.println("Array length: " + numbers.length);
    }

    public static void ArrayListExample() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        System.out.println("ArrayList size: " + numbers.size());

        System.out.println("ArrayList elements for loop:");
        // for loop
        for (int index = 0; index < numbers.size(); index++) {
            System.out.println(numbers.get(index)); 
        }

        System.out.println("ArrayList elements while loop:");
        numbers.add(6);
        //This will cause a compilation error: numbers.add("7");
        int index = 0;
        while (index < numbers.size()) {
            System.out.println(numbers.get(index));
            index++;
        }
    }

    public static void main(String[] args) throws Exception {
        //ArrayExample();
        ArrayListExample();
    }
}
