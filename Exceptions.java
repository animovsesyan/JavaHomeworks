
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Exceptions {

    static Scanner scanner = new Scanner(System.in);

    // 1. Reciprocal of a number
    public static void task1() {
        try {
            System.out.print("Enter an integer: ");
            int number = scanner.nextInt();

            if (number == 0) {
                throw new ArithmeticException("Cannot divide by zero!");
            }

            System.out.println("Reciprocal: " + (1.0 / number));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. Sum of array elements
    public static void task2() {
        try {
            System.out.print("Enter array size: ");
            int size = scanner.nextInt();

            int[] numbers = new int[size];
            int sum = 0;

            System.out.println("Enter array elements:");

            for (int i = 0; i < size; i++) {
                numbers[i] = scanner.nextInt();
                sum += numbers[i];
            }

            System.out.println("Sum: " + sum);

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter integers only.");
            scanner.nextLine();
        } catch (NegativeArraySizeException e) {
            System.out.println("Error: Array size cannot be negative.");
        }
    }

    // 3. Division of two numbers
    public static void task3() {
        try {
            System.out.print("Enter first number: ");
            double a = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double b = scanner.nextDouble();

            if (b == 0) {
                throw new ArithmeticException("Division by zero!");
            }

            System.out.println("Result: " + (a / b));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Read file contents
    public static void task4() {
        try {
            System.out.print("Enter file name: ");
            String fileName = scanner.next();

            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }

            fileScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File does not exist or cannot be opened.");
        }
    }

    // 5. Square root using try-catch-finally
    public static void task5() {
        try {
            System.out.print("Enter a number: ");
            double number = scanner.nextDouble();

            if (number < 0) {
                throw new IllegalArgumentException("Invalid number");
            }

            System.out.println("Square root: " + Math.sqrt(number));

        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid number");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Good bye");
        }
    }

    // 6. Three custom exceptions

    static class FirstException extends Exception {
        public FirstException(String message) {
            super(message);
        }
    }

    static class SecondException extends Exception {
        public SecondException(String message) {
            super(message);
        }
    }

    static class ThirdException extends Exception {
        public ThirdException(String message) {
            super(message);
        }
    }

    public static void throwExceptions(int choice)
            throws FirstException, SecondException, ThirdException {

        if (choice == 1) {
            throw new FirstException("First exception!");
        } else if (choice == 2) {
            throw new SecondException("Second exception!");
        } else {
            throw new ThirdException("Third exception!");
        }
    }

    public static void task6() {
        try {
            System.out.print("Choose exception (1, 2 or 3): ");
            int choice = scanner.nextInt();

            throwExceptions(choice);

        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    // 7. Validate age
    public static void task7() {
        try {
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();

            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Invalid age!");
            }

            System.out.println("Your age: " + age);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter an integer.");
            scanner.nextLine();
        }
    }

    // 8. Validate email
    public static void task8() {
        try {
            System.out.print("Enter email: ");
            String email = scanner.next();

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                throw new IllegalArgumentException("Invalid email address!");
            }

            System.out.println("Valid email!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 9. Quotient of two integers
    public static void task9() {
        try {
            System.out.print("Enter first integer: ");
            int a = scanner.nextInt();

            System.out.print("Enter second integer: ");
            int b = scanner.nextInt();

            if (b <= 0) {
                throw new ArithmeticException("Second number must be positive!");
            }

            System.out.println("Quotient: " + (a / b));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter integers only.");
            scanner.nextLine();
        }
    }

    // 10. Count words in a file
    public static void task10() {
        try {
            System.out.print("Enter file name: ");
            String fileName = scanner.next();

            Scanner fileScanner = new Scanner(new File(fileName));
            int count = 0;

            while (fileScanner.hasNext()) {
                fileScanner.next();
                count++;
            }

            fileScanner.close();

            System.out.println("Number of words: " + count);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File does not exist or cannot be opened.");
        }
    }

    // 11. String operations
    public static void task11() {
        try {
            scanner.nextLine();

            System.out.print("Enter a string: ");
            String input = scanner.nextLine();

            if (input == null || input.isEmpty()) {
                throw new IllegalArgumentException("Input cannot be empty!");
            }

            String upperCase = input.toUpperCase();

            String reversed = new StringBuilder(input).reverse().toString();

            int vowels = 0;
            String vowelList = "aeiouAEIOU";

            for (int i = 0; i < input.length(); i++) {
                if (vowelList.indexOf(input.charAt(i)) != -1) {
                    vowels++;
                }
            }

            System.out.println("Uppercase: " + upperCase);
            System.out.println("Reversed: " + reversed);
            System.out.println("Number of vowels: " + vowels);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: String operation failed.");
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        System.out.println("\n--- TASK 1 ---");
        task1();

        System.out.println("\n--- TASK 2 ---");
        task2();

        System.out.println("\n--- TASK 3 ---");
        task3();

        System.out.println("\n--- TASK 4 ---");
        task4();

        System.out.println("\n--- TASK 5 ---");
        task5();

        System.out.println("\n--- TASK 6 ---");
        task6();

        System.out.println("\n--- TASK 7 ---");
        task7();

        System.out.println("\n--- TASK 8 ---");
        task8();

        System.out.println("\n--- TASK 9 ---");
        task9();

        System.out.println("\n--- TASK 10 ---");
        task10();

        System.out.println("\n--- TASK 11 ---");
        task11();

        scanner.close();
    }
}
