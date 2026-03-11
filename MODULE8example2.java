package LABORATORYEXERCISES6;

import java.util.Scanner;

public class MODULE8example2 {
	
	public static void main(String[]args) 
	{
		Scanner input = new Scanner (System.in);
		
		System.out.print("\n\nEnter Month Number: ");
		int Month_Number= input.nextInt();
		switch(Month_Number)
		{
		case 1:
			System.out.println(Month_Number +" is January");
			break;
		case 2:
			System.out.println(Month_Number +" is February");
			break;
		case 3:
			System.out.println(Month_Number +" is March");
			break;
		case 4:
			System.out.println(Month_Number +" is April");
			break;
		case 5:
			System.out.println(Month_Number +" is May");
			break;
		case 6:
			System.out.println(Month_Number +" is June");
			break;
		case 7:
			System.out.println(Month_Number +" is July");
			break;
		case 8:
			System.out.println(Month_Number +" is August");
			break;
		case 9:
			System.out.println(Month_Number +" is September");
			break;
		case 10:
			System.out.println(Month_Number +" is October");
			break;
		case 11:
			System.out.println(Month_Number +" is November");
			break;
		case 12:
			System.out.println(Month_Number +" is December");
			break;
		default: 
				System.out.println("Not a month number");
		}
		System.out.println("End of Program\n");
}
}