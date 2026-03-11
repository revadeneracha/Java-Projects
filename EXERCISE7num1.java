package LABORATORYEXERCISES6;
import javax.swing.*;
import java.util.Scanner;

public class EXERCISE7num1 {

	public static void main(String[]args) 
	{
	
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter First Number: ");
		double A= input.nextDouble();
		System.out.print("Enter Second Number: ");
		double B= input.nextDouble();
		
		System.out.println("\n\n1. Addition (+).");
		System.out.println("\n2. Subtraction (-).");
		System.out.println("\n3. Multiplication (*).");
		System.out.println("\n4. Division (/).");
		
		System.out.print("\n\nEnter operation number: ");
		int operation_number= input.nextInt();
		
		switch(operation_number)
		
		{
		
		case 1:
			JOptionPane.showMessageDialog(null, "\nThe result is "+(A+B), null, 0, null);
			break;
		case 2:

			System.out.println("\nThe result is "+(A-B));
			break;
		case 3:

			System.out.println("\nThe result is "+(A*B));
			break;
		case 4:

			System.out.println("\nThe result is "+(A/B));
			break;
		
		default:
				System.out.println("\nSorry you've entered wrong operation Number");
		
		
		}
}
}