package MICROPROCESSOR40;

import java.util.Scanner;

public class ArrayAverage {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int totalElements = inputScanner.nextInt();

        int[] numbers = new int[totalElements];
        int sum = 0;

        // Input array values from user
        for (int index = 0; index < totalElements; index++) {
            System.out.print("Enter number " + (index + 1) + ": ");
            numbers[index] = inputScanner.nextInt();
            sum += numbers[index];
        }

        double average = (double) sum / totalElements;
        System.out.println("Average: " + average);

        inputScanner.close();
    }
}

