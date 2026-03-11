package PROJECTOUTPUT;
import java.util.Scanner;
public class samplessquare {

	public static void main(String[] args) {
		
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the side length of the square: ");
        int sideLength = scanner.nextInt();

        if (sideLength <= 0) {
            System.out.println("Please enter a positive side length.");
            return;
        }

        drawSquare(sideLength);
    }

    // Method to draw a square with the given side length
    private static void drawSquare(int sideLength) {
        System.out.println("Shape of the Square:");

        for (int i = 0; i < sideLength; i++) {
            for (int j = 0; j < sideLength; j++) {
                // Print sides only for the first and last rows, and first and last columns
                if (i == 0 || i == sideLength - 1 || j == 0 || j == sideLength - 1) {
                    System.out.print("* ");
                } else {
                    // Print space for the inside of the square
                    System.out.print("  ");
                }
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}
	

