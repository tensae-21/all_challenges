
package project;
    import java.util.Scanner;
public class Project {

   


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Take input
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        // Step 2: Get number of digits
        int numDigits = (int)(Math.log10(number)) + 1;

        // Step 3: Extract first digit
        int firstDigit = number / (int)Math.pow(10, numDigits - 1);

        // Step 4: Extract last digit
        int lastDigit = number % 10;

        // Step 5: Product of first and last digit
        int product = firstDigit * lastDigit;

        // Step 6: Extract second digit
        int secondDigit = (number / (int)Math.pow(10, numDigits - 2)) % 10;

        // Step 7: Extract second-last digit
        int secondLastDigit = (number / 10) % 10;

        // Step 8: Sum of second and second-last digits
        int sum = secondDigit + secondLastDigit;

        // Step 9: Concatenate product and sum
        String finalCode = Integer.toString(product) + Integer.toString(sum);

        // Output the decrypted code
        System.out.println("The decrypted code is: " + finalCode);
    }
}

   
