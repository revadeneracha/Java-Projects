package ACTIVITY_2;
import java.util.Scanner;
public class ACTIVITY_4_INHERITANCE{
	
	public static void main (String[]args) 
	{
		
		Salary salary=new Salary();
		
		salary.INPUT();
		salary.DISPLAY();
		
		
		
	
	}


	
	public static class Employee 
{
	
	public double emp_no;
	public String emp_name;
	public String emp_designation;
	

			
	
	

	
	
}
	public static class Salary extends Employee
{
		
		public double basic;
		public double hra;
		public double da;
		public double gross_sal;
	
		
		void INPUT()
		{
				
				Scanner input=new Scanner(System.in);
				System.out.print("\t\t\t\t\tName: ");
				emp_name=input.next();
				System.out.print("\n\t\t\t\t\tEmployee Number: ");
				emp_no=input.nextInt();
				System.out.print("\n\t\t\t\t\tEmployee Designation: ");
				emp_designation=input.next();
				System.out.print("\n\t\t\t\t\tPlease input Basic Salary: ");
				basic=input.nextDouble();
				System.out.print("\n\t\t\t\t\tPlease input your working hours: ");
				hra=input.nextDouble();
				System.out.print("\n\t\t\t\t\tPlease input your working days: ");
				da=input.nextDouble();
				System.out.print("\n\t\t\t\t\tPlease input your Gross Salary: ");
				gross_sal=input.nextDouble();
		}
			

	 void DISPLAY() 
	 
	{
		 
		
			
			
		 
	System.out.println("\n\t\t\t\t\tHi "+emp_name+" \n\n\t\t\t\t\tYour Employee Number is "+emp_no+" \n\n\t\t\t\t\tYou are designated as "+emp_designation);
	System.out.println("\n\t\t\t\t\tYour Basic Salary is "+basic+"\n\n\t\t\t\t\tYou have " +da + " Working Days "+"\n\n\t\t\t\t\tYou need to work " + hra+" hours in "+ da+" days" );
	System.out.println("\n\t\t\t\t\tYour Gross Salary is: "+ gross_sal );
		
		 
		 
}
}
	
}
