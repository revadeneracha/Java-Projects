package LABORATORYEXERCISES6;

import java.util.Scanner;

public class NUMBER2 {

	public static void main(String[]args) 
	{
		
	
		Scanner input = new Scanner (System.in);
		
		System.out.println("\n\n1. Addition (+).");
		System.out.println("2. Subtraction (-).");
		System.out.println("3. Multiplication (*).");
		System.out.println("4. Division (/).");
		System.out.println("5. Square root ().");
		
		
		
		System.out.print("\n\nEnter operation number: ");
		double C= input.nextDouble();
		
		
			if (C==1)
				{
				System.out.print("Enter first Number  : ");
					double A= input.nextDouble();
				System.out.print("Enter second Number : ");
					double B= input.nextDouble();
				System.out.println("The result is " +(A+B));
				}
		else
	
			if (C==2)
			{
				System.out.print("Enter first Number : ");
				
					double K= input.nextDouble();
				System.out.print("Enter second Number : ");
					double D= input.nextDouble();
				System.out.println("The result is " +(K-D));
			}
		else
		
			if (C==3)
			{
				System.out.print("Enter first Number : ");
					double E= input.nextDouble();
				System.out.print("Enter second Number: ");
					double F= input.nextDouble();
				System.out.println("The result is " +(E*F));	
			}
		else
				
			if (C==4)
				{
				System.out.print("Enter first Number : ");
				
					double G= input.nextDouble();
				System.out.print("Enter second Number : ");
					double H= input.nextDouble();
				System.out.println("The result is " +(G/H));
				}
		else			
			if (C==5)
			{
				System.out.print("Plese Enter Number : ");
			double I= input.nextDouble();
			
				System.out.println("The result is " +Math.sqrt(I));
			}
		else
				System.out.println("CANNOT BE SOLVED");
			
				
		
	
	
}
}