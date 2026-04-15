import java.util.Scanner;

public class gcdCalculation {



        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Input two numbers
            System.out.print("Enter the first number: ");
            int num1 = scanner.nextInt();

            System.out.print("Enter the second number: ");
            int num2 = scanner.nextInt();

            // Calculate GCD
            int gcd = findGCD(num1, num2);

            // Output the result
            System.out.println("The GCD of " + num1 + " and " + num2 + " is: " + gcd);

            scanner.close();
        }

        public static int findGCD(int a, int b) {
            // Using loop to find GCD
            while (b != 0) {
                int temp = b;
                b = a % b;
                a = temp;
            }
            return a; // When b becomes 0, a contains the GCD
        }
    }
