package ACTIVITY_6;

import java.util.Scanner;

public class POLYMORPHISM {

	
	public static void main(String[]args)
	{
		Scanner input=new Scanner (System.in);
			displaytop();
			Employee employee=new Employee();
			Employee manager=new Manager();
			Employee Programmer=new Programmer();
			System.out.print("\n\t\t\t\t\t\t\t\t\t\t1.Employee \n\t\t\t\t\t\t\t\t\t\t2.Manager \n\t\t\t\t\t\t\t\t\t\t3. Programmer \n\t\t\t\t\t\t\t\t\t\t(Choose the number)\n\t\t\t\t\t\t\t\t\tWhat is your Position? ");
			int position=input.nextInt();
			switch (position)
			{
			case 1:
				System.out.println("\t\t\t\t\t\t\t\t\tAs an excelent Employee your Total Salary is: "+employee.calculateSalary()+" Pesos");
			
				break;
			case 2:
				System.out.println("\t\t\t\t\t\t\t\t\tAs an excelent Manager your Total Salary is: "+manager.calculateSalary()+" Pesos");
			
				break;
			case 3:
				System.out.println("\t\t\t\t\t\t\t\t\tAs an excelent Programmer your Total Salary is: "+Programmer.calculateSalary()+" Pesos");
			
				break;
				default: 
			System.out.println("ERROR PROGRAM TERMINATED!!");
			}
			displaybottom();
		
	}

			

	
	
	//FOR DISPLAY
	  public static void displaytop()

		{
		  System.out.println("\n\t\t\t\t\t\t\t\t\t\tCPE05: OBJECT ORIENTED PROGRAMMING ");
			System.out.println("\n\t\t\t\t\t\t\t\t\t\t   Activity 5: POLYMORPHISM\n");
			for (int rows=0; rows<=20;rows++)
				System.out.print("================");	
		}
	  
	  public static void displaybottom()

		{
		for (int rows=0; rows<=20;rows++)
				System.out.print("================");	
		}
	
}
		
	//class for employee	
class Employee
{
	
	public double calculateSalary()
	
	{
		Scanner input=new Scanner (System.in);
		System.out.print("\n\t\t\t\t\t\t\t\t\t\tPlease enter your name: ");
		String Name=input.next();
		System.out.print("\n\t\t\t\t\t\t\t\t\t\tHow many days did you work? ");
		double Working_days=input.nextInt();
		System.out.print("\n\t\t\t\t\t\t\t\t\t\tHow many hours is your total overtime? ");
		double Overtime=input.nextInt();
		
		System.out.println("\t\t\t\t\t\t\t\tHi "+Name+" Good work on working in "+Working_days+" days  with a total of "+ Overtime+" hours of Overtime.");
		
	
		double Total_Overtime=(188*0.25)*Overtime;
		double Salary_of_Employee=(Working_days*505.23)+Total_Overtime;
		return Salary_of_Employee;
	}
	
	}

	
	
	//class for manager (Override)
class Manager extends Employee
	{
		public double calculateSalary()
		{
			
				Scanner input=new Scanner (System.in);
				System.out.print("\n\t\t\t\t\t\t\t\t\t\tPlease enter your name: ");
				String Name=input.next();
				System.out.print("\n\t\t\t\t\t\t\t\t\t\tHow many days did you work? ");
				double Working_days=input.nextInt();
				System.out.print("\n\t\t\t\t\t\t\t\t\t\tHow many hours is your total overtime? ");
				double Overtime=input.nextInt();
				
				System.out.println("\t\t\t\t\t\t\t\tHi "+Name+" Good work on working in "+Working_days+" days  with a total of "+ Overtime+" hours of Overtime.");
				
				
				double Total_Overtime=(634*0.25)*Overtime;
				double Salary_of_Manager=(Working_days*1535)+Total_Overtime;
				return Salary_of_Manager;
			}
		
				
		}
		
		
	// class for Programmer (Override)
class Programmer extends Employee
	{
	public double calculateSalary()
		{
			
			Scanner input=new Scanner (System.in);
			System.out.print("\n\t\t\t\t\t\t\t\t\t\tPlease enter your name: ");
			String Name=input.next();
			System.out.print("\n\t\t\t\t\t\t\t\t\t\tHow many days did you work? ");
			double Working_days=input.nextInt();
			System.out.print("\n\t\t\t\t\t\t\t\t\t\tHow many hours is your total overtime? ");
			double Overtime=input.nextInt();
			
			System.out.println("\t\t\t\t\t\t\t\tHi "+Name+" Good work on working in "+Working_days+" days  with a total of "+ Overtime+" hours of Overtime.");
			
			double Total_Overtime=(133*0.25)*Overtime;
			double Salary_of_Programmer=(Working_days*1656)+Total_Overtime;
			return Salary_of_Programmer;
		}
		
			
	}			
		
	

