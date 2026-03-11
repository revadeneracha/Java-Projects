package MICROPROCESSOR40;
import java.util.Scanner;

public class EvenOddCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for number of elements
        System.out.print("How many numbers will you enter? ");
        int count = scanner.nextInt();

        int evenCount = 0, oddCount = 0;

        // Read numbers and count even/odd
        for (int i = 0; i < count; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            int number = scanner.nextInt();

            if (number % 2 == 0)
                evenCount++;
            else
                oddCount++;
        }

        System.out.println("Even: " + evenCount + ", Odd: " + oddCount);

      
    }
}
