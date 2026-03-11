package EXERCISES4;
import java.util.Scanner;
public class INPUTSTATEMENT2 {

	public static void main(String []args )
	{	
	
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the 1st side of the rectangle: ");
		int A = input.nextInt();
		System.out.print("Enter the 2nd side of the rectangle: ");
		int B = input.nextInt();
		
		System.out.println("The area of the rectangle is: "+ A*B +"\nThe perimeter of the rectangle is: "+ (A*2+B*2));
		
		
	
}
}