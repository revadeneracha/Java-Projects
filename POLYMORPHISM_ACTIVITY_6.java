package ACTIVITY_6;
import java.util.Scanner;
public class POLYMORPHISM_ACTIVITY_6 {

	
	public static void main(String[]args)
	{
			displaytop();
			Employee employee=new Employee();
			employee.calculateSalary();
			
			
			displaybottom();
		
	}
		
		
	//class for employee	
	static class Employee
{
	
	void calculateSalary()
	
	{
		Scanner input=new Scanner (System.in);
		System.out.print("Please enter your name: ");
		String Name=input.next();
		System.out.print("\n How many days did you work? ");
		double Working_days=input.nextInt();
		System.out.print("\nHow many hours is your total overtime? ");
		double Overtime=input.nextInt();
		
		System.out.println("Hi "+Name+" Good work on working in "+Working_days+" days  with a total of "+ Overtime+" hours of Overtime.");
		System.out.println("As an excelent Employee your Total Salary is: "+calculation(Working_days,Overtime));
	}
	public double calculation(double Working_days, double Overtime)
	{
		double Total_Overtime=Overtime*250;
		double Salary_of_Employee=(Working_days*500)+Total_Overtime;
		return Salary_of_Employee;
		
	}
	
	
	//class for manager (Override)
	static class Manager extends Employee
	{
		void calculateSalary()
		{
			
			
		}
		
		
	}
	// class for Programmer (Override)
	static class Programmer extends Employee
	{
		void calculateSalary()
		{
			
			
			
		}
		
		
	}
		
		
		
}
	  //FOR DISPLAY
	  public static void displaytop()

		{
		  System.out.println("\n\t\t\t\t\t\t\t\t\t\tCPE05: OBJECT ORIENTED PROGRAMMING ");
			System.out.println("\n\t\t\t\t\t\t\t\t\t\t   Activity 5: Encapsulation\n");
		for (int rows=0; rows<=20;rows++)
				System.out.print("==================");	
		}
	  
	  public static void displaybottom()

		{
		for (int rows=0; rows<=20;rows++)
				System.out.print("==================");	
		}
		
		
		
	}
		

