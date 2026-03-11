package LOOPS;
import java.util.Scanner;

public class LAB7NUMB{

	
	public static void main(String[]args)
	{
		Scanner input=new Scanner(System.in);
		
		System.out.print("Enter Start: ");
		int Start=input.nextInt();
		System.out.print("Enter End: ");
		int End=input.nextInt();
		
        while (Start<=End)
        {
        	System.out.println(Start);
        	Start++;
        	
        }
		
		
		
}
}