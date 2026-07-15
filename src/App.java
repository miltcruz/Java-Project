import java.util.Scanner;

import parts.Engine;
import parts.Wheel;

public class App {

    public static void EdgeCases() {
        int[] numbers = {1, 2, 3, 4, 5, 6};
        int sum = Utils.sumOfEvens(numbers);

        System.out.println("Sum of even numbers: " + sum);
        System.out.println(Utils.countOccurrences(new int[]{2, 2, 2}, 2)); // Expected output: 3

        // Additional test cases (empty array, null array, single element, negative numbers, all equal elements)
        System.out.println(Utils.sumOfEvens(new int[]{})); // Expected output: 0
        System.out.println(Utils.sumOfEvens(null)); // Expected output: 0
        System.out.println(Utils.sumOfEvens(new int[]{-2, -4, -6})); // Expected output: -12
        System.out.println(Utils.countOccurrences(new int[]{}, 1)); // Expected output: 0
        System.out.println(Utils.countOccurrences(null, 1)); // Expected output: 0
        System.out.println(Utils.countOccurrences(new int[]{5}, 5)); // Expected output: 1
        System.out.println(Utils.countOccurrences(new int[]{3, 3, 3}, 3)); // Expected output: 3
    }


    public static void StudentTestCases() {
        Student ana = new Student("Ana", 1, 3.8);
        Student bob = new Student("Bob", 2, 3.5);
        Student anaj = new Student("Ana Jones", 1, 3.8);

        System.out.println(ana.toString()); // Expected output: Ana (ID: 1, GPA: 3.8)
        System.out.println(bob.toString()); // Expected output: Bob (ID: 2, GPA: 3.5)
        System.out.println(ana.equals(bob)); // Expected output: false
        System.out.println(ana.equals(anaj)); // Expected output: true
    }

    public static void CarTestCase() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter engine type (diesel, gasoline, electric, hybrid): ");
            String engineType = scanner.nextLine();
            System.out.print("Enter engine horsepower: ");
            int horsepower = Integer.parseInt(scanner.nextLine());

            Engine engine = new Engine(engineType, horsepower);

            System.out.print("Enter number of wheels: ");
            int numWheels = Integer.parseInt(scanner.nextLine());
            Wheel[] wheels = new Wheel[numWheels];

            for (int i = 0; i < numWheels; i++) {
                System.out.print("Enter size of wheel " + (i + 1) + ": ");
                double size = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter pressure of wheel " + (i + 1) + ": ");
                double pressure = Double.parseDouble(scanner.nextLine());
                wheels[i] = new Wheel(size, pressure);
            }

            Car car = new Car();
            car.setEngine(engine);
            car.setWheels(wheels);

            System.out.println(car.toString());
        }
        catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            scanner.close();
        }
    }

    public static void main(String[] args) throws Exception {
        //EdgeCases();
        //StudentTestCases();
        CarTestCase();
    }
}
