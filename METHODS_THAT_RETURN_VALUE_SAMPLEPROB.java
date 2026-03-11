package MODULE11_METHODS;
import java.util.Scanner;
public class METHODS_THAT_RETURN_VALUE_SAMPLEPROB {

	public static void main (String[]args)
	{
		double bill;
		Scanner input= new Scanner(System.in);
		
		System.out.print("Enter the number of items purchased: ");
		int number=input.nextInt();
		
		System.out.print("Enter the price per item: $");
		double price=input.nextDouble();
	
		
		bill= total_cost(number,price);
	System.out.println(number+ " items at $"+ price+" each\nFinal bill, including tax, is $" +bill);
	
	}

	
	
	

	public static double total_cost(int number_par, double price_par)
	{
	
		final double TAX_RATE=0.05;
		double subtotal;
	
		subtotal=price_par*number_par;
		return(subtotal+subtotal*TAX_RATE);		
	
	}
}