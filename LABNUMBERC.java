package LOOPS;

import java.util.Scanner;

public class LABNUMBERC {
	public static void main(String[]args)
	{
		Scanner input=new Scanner(System.in);
		
		int number=1; int Appear=0;
		
		System.out.print("Enter number to search for: ");
		int Search=input.nextInt();
		System.out.print("Enter a number:(20 times): ");
		
		while (number<=20)
	{
		int target=input.nextInt();
		if (target==Search)
		Appear++;
		number++;
	}
		System.out.println("The number ("+Search+") occurred "+Appear+" times in your input.");
		
		
}
}
