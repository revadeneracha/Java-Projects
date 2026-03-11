package ACITIVITY_7;
import java.util.Scanner;
public class ABSTRACTION {
	
		public static void main (String[]args) 
	{
			displaytop();
			Scanner input=new Scanner(System.in);
			System.out.print("\n\t\t\t\t\t\t\t\t\t\tWhat is your position? \n\t\t\t\t\t\t\t\t\t(Please input the number of your position)\n\t\t\t\t\t\t\t\t\t\t1. Manager \n\t\t\t\t\t\t\t\t\t\t2. Programmer \n\t\t\t\t\t\t\t\t\t\tWhat is your choice? ");
			int decision=input.nextInt();
			switch(decision)
			{
			case 1:
				Employee myManager= new Manager();
				myManager.EmployeeInformation();
				System.out.println("\n\t\t\t\t\t\t\t\t\t\t\tYour Total salary is: "+ myManager.calculateSalary());
				myManager.displayInfo();
				break;
			case 2:
				Employee myProgrammer=new Programmer();
				myProgrammer.EmployeeInformation();
				System.out.println("\n\t\t\t\t\t\t\t\t\t\t\tYour Total salary is: "+ myProgrammer.calculateSalary());
				myProgrammer.displayInfo();
				break;
			default: 
				System.out.println("ERORR!! PROGRAM TERMINATED!!");
			}
			displaybottom();
		
			
			
			
			
			
	}
	
		//FOR DISPLAY
		  public static void displaytop()

			{
			  System.out.println("\n\t\t\t\t\t\t\t\t\t\tCPE05: OBJECT ORIENTED PROGRAMMING ");
				System.out.println("\n\t\t\t\t\t\t\t\t\t\t   Activity 7: ABSTRACTION\n");
				for (int rows=0; rows<=20;rows++)
					System.out.print("================");	
			}
		  
		  public static void displaybottom()

			{
			for (int rows=0; rows<=20;rows++)
					System.out.print("================");	
			
			}
}


abstract class Employee
{
	public String emp_name;
	public double emp_no;
	
	public int Working_days;
	public int Overtime;

	
	//abstract methods 
	abstract double calculateSalary();
	abstract void displayInfo();
	
	//concrete method
		void EmployeeInformation ()
		{
			
			Scanner input=new Scanner(System.in);
			System.out.print("\n\t\t\t\t\t\t\t\t\t\tName: ");
			emp_name=input.next();
			System.out.print("\n\t\t\t\t\t\t\t\t\t\tEmployee Number: ");
			emp_no=input.nextInt();
			System.out.print("\n\t\t\t\t\t\t\t\t\t\tHow many days did you work? ");
			Working_days=input.nextInt();
			System.out.print("\n\t\t\t\t\t\t\t\t\t\tHow many hours is your total overtime? ");
			Overtime=input.nextInt();
		}
	
}
//subclass
class Manager extends Employee
{
	
	public double calculateSalary()
	{
		System.out.println("\n\t\t\t\t\t\t\t\t\t\t\t\tManager Payslip");
		double Total_Overtime=(634*0.25)*Overtime;
		double Salary_of_Manager=(Working_days*1535)+Total_Overtime;
		return Salary_of_Manager;
		
	}
	void displayInfo()
	{
		System.out.println("\n\t\t\t\t\t\t\t\t\t\t\t\tManager's Information");
		System.out.println("\n\t\t\t\t\t\t\t\t\t\tName: "+emp_name+"\n\t\t\t\t\t\t\t\t\t\tEmployee Number "+emp_no+"\n\t\t\t\t\t\t\t\t\t\tYou are designated as Manager \n\t\t\t\t\t\t\t\t\t\tYou've work in: "+Working_days+" days and have a "+Overtime+" hours of total overtime.");
	}
	
}
//subclass
class Programmer extends Employee
{
	
	public double calculateSalary()
	{
		System.out.println("\n\t\t\t\t\t\t\t\t\t\t\t\tProgrammers Payslip");
		double Total_Overtime=(133*0.25)*Overtime;
		double Salary_of_Programmer=(Working_days*1656)+Total_Overtime;
		return Salary_of_Programmer;
		
	}
	void displayInfo()
	{
		System.out.println("\n\t\t\t\t\t\t\t\t\t\t\t\tProgrammer's Information");
		System.out.println("\n\t\t\t\t\t\t\t\t\t\tName: "+emp_name+"\n\t\t\t\t\t\t\t\t\t\tEmployee Number "+emp_no+"\n\t\t\t\t\t\t\t\t\t\tYou are designated as Programmer \n\t\t\t\t\t\t\t\t\t\tYou've work in: "+Working_days+" days and have a "+Overtime+" hours of total overtime.");
	}
	
}




