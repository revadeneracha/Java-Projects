package LABORATORYEXERCISES6;

	import java.util.Scanner;

public class NUMBER1 {

	public static void main (String[]args)
	{
	
		Scanner input = new Scanner (System.in);
		
		System.out.print("Input number x: ");
		int x = input.nextInt();

			if ((x>=0)&&(x<=9))
				System.out.println("0 to 9");
			else 
				
				if ((x>=10) && (x<=19))
				System.out.println("10 to 19");
			else 
				if ((x>=20) && (x<=29))
				System.out.print("20 to 29");	
			else
					System.out.println("None of the categories");
		
		
}
}