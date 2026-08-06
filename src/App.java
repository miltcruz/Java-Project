import java.util.ArrayList;
import java.util.Scanner;

import accounts.Account;
import accounts.CheckingAccount;
import accounts.SavingsAccount;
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
            // numWheels = 4; // Example of setting the number of wheels to 4
            Wheel[] wheels = new Wheel[numWheels];
            Car car = new Car();
            
            for (int index = 0; index < numWheels; index++) {
                // 0 < 4, 1 < 4, 2 < 4, 3 < 4, 4 < 4 (false) => loop ends
                // index++ = index = index + 1
                System.out.print("Enter size of wheel " + (index + 1) + ": ");
                double size = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter pressure of wheel " + (index + 1) + ": ");
                double pressure = Double.parseDouble(scanner.nextLine());
                
                //wheels[0] = new Wheel(16.0, 32.0); // Example of setting the first wheel
                //wheels[1] = new Wheel(17.0, 30.0); // Example of setting the second wheel
                //wheels[2] = new Wheel(18.0, 28.0); // Example of setting the third wheel
                //wheels[3] = new Wheel(19.0, 26.0); // Example of setting the fourth wheel
                wheels[index] = new Wheel(size, pressure);
            }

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

    public static void AccountTestCases() {
        // Create a CheckingAccount with valid parameters
        Account savings = new SavingsAccount("Angie Saver", 500, 3);
        Account checking = new CheckingAccount("Mike Checker", 300, 1.50, 100);

        ArrayList<Account> accounts = new ArrayList<>();
        accounts.add(savings);
        accounts.add(checking);

        System.out.println("Polymorphic deposits and withdrawals:");
        for (Account account : accounts) {
            System.out.println("Starting: " + account.toString());
            account.deposit(200);
            try {
                account.withdraw(150);
            } catch (Exception e) {
                System.out.println("Withdrawal blocked for account: " + e.getMessage());
            }
            System.out.println("Ending: " + account);
        }

        SavingsAccount limitDemo = new SavingsAccount("Taylor Limit", 1200, 5);
        System.out.println("\nWithdrawal limit demo for: " + limitDemo);
        for (int i = 0; i < 6; i++) {
            try {
                limitDemo.withdraw(50);
                System.out.println("Withdrawal " + (i + 1) + " succeeded. Current: " + limitDemo);
            } catch (Exception e) {
                System.out.println("Withdrawal " + (i + 1) + " blocked: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) throws Exception {
        //EdgeCases();
        //StudentTestCases();
        //CarTestCase();
        AccountTestCases();
    }
}
