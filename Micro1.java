package MICROPROCESSOR40;
import java.util.Scanner;

public class Micro1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter second number: ");
        int secondNumber = input.nextInt();

        System.out.print("Enter third number: ");
        int thirdNumber = input.nextInt();

        int maximum;
        if (firstNumber >= secondNumber && firstNumber >= thirdNumber)
            maximum = firstNumber;
        else if (secondNumber >= firstNumber && secondNumber >= thirdNumber)
            maximum = secondNumber;
        else
            maximum = thirdNumber;

        System.out.println("Maximum is: " + maximum);
    }
}





