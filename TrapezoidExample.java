package PROJECTOUTPUT;
public class TrapezoidExample {

    public static void main(String[] args) {
    	for (int r=1; r <=5; r++)
		{
			for (int c=15; c >=r; c--)
	
				System.out.print(" ");
			
			for (int c=0; c <=r; c++)
				System.out.print("*");
			System.out.print("");
			
			for (int c=-7; c <=r; c++)
				System.out.print("*");

			
			
			System.out.println();
		}}
}