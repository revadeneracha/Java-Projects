package MODULE11_METHODS;
import java.util.Scanner;
public class LABORATORY_EXERCISE {

	public static void main (String[]args)
	{
		
		Scanner input= new Scanner(System.in);
		
		double total_burned_calories=0;
		String activity=null;
		double wrong_input=0,cont=0;
		
		System.out.println("\t\t\t\t\t\tTHIS IS A PROGRAM THAT COMPUTES YOUR PHYSICAL ACTIVITY BURN CALORIES");
		System.out.println("\t\t\t\t\t\t\t\t\tWELCOME TO CALORIECULATOR");
		for (int rows=0; rows<=20;rows++)
			System.out.print("==================");
		
		
		for (int rows=0; rows<=20;rows++)
			System.out.print("__________________");
		
		for(int loop=0;loop<1;)
		{
		
			System.out.print("\n\n\n\t\t\t\t\t\t\t\tPlease Input Your Weight(in pounds): ");
			double weight=input.nextDouble();
			
			if (weight<=0)
				System.out.print("\t\t\t\t\t\t\t\tINVALID INPUT!!");
			
			else
			{	
			
		for (int rows=0; rows<=20;rows++)
				System.out.print("__________________");
			
		System.out.print("\n\t\t\t\t\t\t\tACTIVIES");System.out.println("\t\t\t\t\tCALORIES BURNED PER HOUR");
		System.out.print("\n\t\t\t\t\t\t   1. JUMPING ROPE");System.out.println("\t\t\t\t\t\t 3.8");
		System.out.print("\n\t\t\t\t\t\t   2. WALKING");System.out.println("\t\t\t\t\t\t\t 2.4");
		System.out.print("\n\t\t\t\t\t\t   3. HOUSE CLEANING");System.out.println("\t\t\t\t\t\t 1.6");
		System.out.print("\n\t\t\t\t\t\t   4. RUNNING");System.out.println("\t\t\t\t\t\t\t 2.5");
		System.out.print("\n\t\t\t\t\t\t   5. SWIMMING");System.out.println("\t\t\t\t\t\t\t 3.8");
		
		for (int rows=0; rows<=20;rows++)
			System.out.print("__________________");
			
		
		System.out.print("\n\n\t\t\t\t\t\t\t\tPlease Input The Number of Activity You Did: ");
		int num_exer=input.nextInt();
		wrong_input=(double) calorie_burned(num_exer);
		
		if (wrong_input==1||weight<=0||num_exer<=0||num_exer>5)
		{
			System.out.print("\n\t\t\t\t\t\t\t\tINVALID INPUT!!\n\n");
		}
		else
		{
			System.out.print("\n\n\t\t\t\t\t\t\t\tPlease Input the hours of "+ activity(num_exer)+"?  ");
			
		int hours=input.nextInt();
		
			total_burned_calories+=total_burned_calories(weight,hours,calorie_burned(num_exer));
			System.out.println("\n\n\t\t\t\t\t\t\t\tYou are "+ activity(num_exer) +" for "+hours+" hours."+ "\n\n\t\t\t\t\t\t\t\tCongratulations you have burned a total of "+total_burned_calories+" calories.");
		
		for (int rows=0; rows<=20;rows++)
				System.out.print("==================");
		
		
		System.out.print("\n\n\t\t\t\t\t\t\t\tYou did more of these exercises? PRESS [1]:  ");
		System.out.print("\n\t\t\t\t\t\t\t\tYou want to start again? PRESS [2]:  ");
		System.out.print("\n\t\t\t\t\t\t\t\tYou are done? PRESS[ Any number]:  ");
		cont=input.nextInt();
		
		if (cont==1)
		{
			wrong_input=0;
		}
		else
			if(cont==2)
			{
				total_burned_calories=0;
				wrong_input=0;
			}
			else
				loop++;
		}}}
		System.out.println("\n\n\t\t\t\t\t\t\t\tTHANKYOU FOR USING CALORIECULATOR\n\n\t\t\t\t\t\t\t\tUntil Again Stay Fit Godbless");
		System.out.println("\n\t\t\t\t\t\t\t\tProgram end!");
		
	}
	
	public static double total_burned_calories(double weight_met,int hours_met,double calorie_met)
	{
		
		double total_burned_calories= weight_met*hours_met*calorie_met;
		return total_burned_calories;
	}
	
	public static String activity(int num_exer)
	{
		double calorie_burned=0;
		String activity=null;
		switch(num_exer)
		{
		case 1:
			activity="JUMPING ROPE";
			break;
		case 2:
			activity="WALKING";
			break;
		case 3:
			activity="HOUSE CLEANING";
			break;
		case 4:
			activity="RUNNING";
			break;
		case 5:
			activity="SWIMMING";
			break;			
		}
		return activity;
		
		
		}
	
    
	public static double calorie_burned(int num_exer)
		{
			double calorie_burned=0;
			String activity;
			
			switch(num_exer)
			{
			case 1:
				calorie_burned=3.8;
				activity="JUMPING_ROPE";
				break;
			case 2:
				calorie_burned=2.4;
				activity="WALKING";
				break;
			case 3:
				calorie_burned=1.6;
				activity="HOUSE_CLEANING";
				break;
			case 4:
				calorie_burned=2.5;
				activity="RUNNING";
				break;
			case 5:
				calorie_burned=3.8;
				activity="SWIMMING";
				break;
			default:
				calorie_burned=0;		
			}
			return calorie_burned;
		}
		
		

		
		
	}

          
