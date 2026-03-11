package MODULE11_METHODS;

public class EXAMPLEPROB_2 {

	public static void main (String[]args)
	{
		
		
		System.out.println("SUM OF 1-10 is "+ sum(1,10));
		System.out.println("SUM OF 20-30 is "+ sum(20,30));
		System.out.println("SUM OF 35-45 is "+ sum(35,45));
		
	}
	

	public static int sum(int n1,int n2)
	{
	
		int sum=0;
	for(int n=n1; n<=n2;n++)
	
		sum+=n;
	
		return (sum);		
	
	}
}