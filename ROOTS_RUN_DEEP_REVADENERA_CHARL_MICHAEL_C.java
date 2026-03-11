package PROJECT_AGRICULTURE;
import java.util.Scanner;
public class ROOTS_RUN_DEEP_REVADENERA_CHARL_MICHAEL_C {

	
	//Main Program
	public static void main (String[]args)
	{
		display();
	{
		loop();
	}
	}
	
	//design for Upper part
	public static void display()

	{
		System.out.println("\t\t\t\t\t\t\t\t\t\tWELCOME TO ROOTS RUN DEEP ");
		System.out.println("\t\t\t\t\t\tThis Program will help you to know how many plants can be planted in your land");
		
	for (int rows=0; rows<=20;rows++)
			System.out.print("==================");	
	}
	
	
	//Choosing the type of Field
	
	public static void Type_Field()

	{
		
		Scanner input=new Scanner(System.in);
		
		
		
		System.out.println("\n\t\t\t\t\t\t\tWhat type of field you want to aim? ");
		System.out.println("\n\t\t\t\t\t\t\t\t1. Rice Field: ");
		System.out.println("\t\t\t\t\t\t\t\t2. Corn Field: ");
		System.out.println("\t\t\t\t\t\t\t\t3. Vegetable Field: ");
		System.out.println("\t\t\t\t\t\t\t\t4. Fruit Field: ");
		System.out.print("\n\n\t\t\t\t\t\t\tPLEASE INPUT YOUR CHOICE: ");
	
		int Classification= input.nextInt();
		
		switch (Classification)
		
		{
		case 1:
			System.out.println("\n\t\t\t\t\t\t\tYou've entered Rice Field: ");
					  Rice_Field();
					  break;
		case 2:
			System.out.println("\n\t\t\t\t\t\t\tYou've entered Corn Field: ");
			 		  Corn_Field();
			 		  
			
			break;
		case 3:
			System.out.println("\n\t\t\t\t\t\t\t\t\tYou've entered Vegetable Field: ");
					  Vegetable_Field();
			
					
			break;
		case 4:
			System.out.println("\n\t\t\t\t\t\t\tYou've entered Fruit Field: ");
			 		  Fruit_Field();			
			break;
		default: 
			System.out.println("\n\t\t\t\t\t\t\tINCORRECT");
			
		}				
		

 
		
	}
	
		//void method for Rice_Field
	
	public static void  Rice_Field()
	
	{
		Scanner input=new Scanner(System.in);
		System.out.println("\t\t\t\t\t\t\tNOTE!! SIZE IS REQUIRED MEASURED IN SQUAREMETERS");
		System.out.print("\t\t\t\t\t\t\t\tWhat size is your Land Area: ");
		
		double Rice_land=input.nextDouble();
	
		final int distance=1;
		
		System.out.println("\n\t\t\t\t\t\t\tThe Rice that can be Planted in your Rice Field is "+ Rice_Land_Size(Rice_land) +" Rice and the distance required is "+ distance + " feet.");
	}


	
		//return values for Rice_Field
	
	public static double Rice_Land_Size(double Rice_land)
		{
	
			double	Rice_Land_Size=Rice_land*7;
			return Rice_Land_Size;	
			
		}
		
		//void method for Corn_Field
		
	public static void  Corn_Field()
		
		{
			Scanner input=new Scanner(System.in);
			System.out.println("\t\t\t\t\t\t\tNOTE!! SIZE IS REQUIRED MEASURED IN SQUAREMETERS");
			System.out.print("\t\t\t\t\t\t\tWhat size is your Land Area: ");
			
			double Corn_land=input.nextDouble();
		
			final int distance=3;
		
			System.out.println("\n\t\t\t\t\t\t\tThe Corns that can be Planted in your Corn Field is "+ Corn_Land_Size(Corn_land) +" Corns and the distance required is "+ distance + " foot.");
		}
		
		//return values for Corn_Field
		
	public static double Corn_Land_Size(double Corn_land)
			{
		
				double	Corn_Land_Size=Corn_land*4;
				return Corn_Land_Size;	
				
			}
			
	//void method for Vegetable_Field
			
	public static void  Vegetable_Field()
			
			{
				Scanner input=new Scanner(System.in);
				System.out.println("\t\t\t\t\t\t\t\t\tWhat type of Vegetable Plant Do you want? ");
				for (int rows=0; rows<=12;rows++)
				{System.out.print("________________");}
				System.out.println("\n\t\t\t\t\t| Creeping Vegetables | Leafy Vegetables | Underground Vegetables | Tree Like Vegetables | Perennial Vegetables |");
				for (int rows=0; rows<=12;rows++)
					{System.out.print("________________");}
				
				System.out.println("\n\t\t\t\t\t| Pumpkin	      | Cabbage 	 | Carrot 		  | Malunggay	         | Tomato	        |\n\t\t\t\t\t| Lady Finger 	      | Broccoli 	 | Yam 			  | 			 | Chillies             |");
				
				System.out.println("\n\n\t\t\t\t\t\t\t(NOTE!! THE ABOVE VEGETABLES ARE THE EXAMPLES)\n\n\t\t\t\t\t\t\t What vegetable do you want? 	");
				System.out.println("\t\t\t\t\t\t\t1. Creeping Plants\n\t\t\t\t\t\t\t2. Leafy Vegetables\n\t\t\t\t\t\t\t3. Underground Vegetables\n\t\t\t\t\t\t\t4. Tree Like Vegetables\n\t\t\t\t\t\t\t5. Perennial Vegetables");
				System.out.print("\n\n\t\t\t\t\t\t\tPLEASE INPUT YOUR CHOICE: ");
				int choice=input.nextInt();
				
				switch(choice)
				{
				case 1:
					System.out.println("\n\t\t\t\t\t\t\tYou've entered Creeping Vegetables: ");
					System.out.println("\n\t\t\t\t\t\t\tNOTE!! SIZE IS REQUIRED MEASURED IN SQUAREMETERS");
					System.out.print("\t\t\t\t\t\t\tWhat size is your Land Area: ");
					
					double Creeping=input.nextDouble();
					int creeping_distance=1;
					double Creeping_Vegetable=Creeping*4;
					System.out.println("\n\t\t\t\t\t\t\tThe Vegetables that can be Planted in your Vegetable Field is "+ Creeping_Vegetable +" Vegetables and the distance required is "+ creeping_distance + " feet.");
							  break;
				case 2:
					System.out.println("\n\t\t\t\t\t\t\tYou've entered Leafy Vegetables : ");
					System.out.println("\n\t\t\t\t\t\t\tNOTE!! SIZE IS REQUIRED MEASURED IN SQUAREMETERS");
					System.out.print("\t\t\t\t\t\t\tWhat size is your Land Area: ");
					
					double Leafy=input.nextDouble();
					int leafy_distance=1;
					double Leafy_Vegetable=Leafy*16;
					System.out.println("\n\t\t\t\t\t\t\tThe Vegetables that can be Planted in your Vegetable Field is "+ Leafy_Vegetable +" Vegetables and the distance required is "+ leafy_distance + " feet.");
					break;
				case 3:
					System.out.println("\n\t\t\t\t\t\t\tYou've entered Underground Vegetables: ");
					System.out.println("\n\t\t\t\t\t\t\tNOTE!! SIZE IS REQUIRED MEASURED IN SQUAREMETERS");
					System.out.print("\t\t\t\t\t\t\tWhat size is your Land Area: ");
					
					double Underground=input.nextDouble();
					int underground_distance=1;
					double Underground_Vegetable=Underground*6;
					System.out.println("\n\t\t\t\t\t\t\tThe Vegetables that can be Planted in your Vegetable Field is "+ Underground_Vegetable +" Vegetables and the distance required is "+ underground_distance + " feet.");
					
							
					break;
				case 4:
					System.out.println("\n\t\t\t\t\t\t\tYou've entered Tree Like Vegetables: ");
					System.out.println("\n\t\t\t\t\t\t\tNOTE!! SIZE IS REQUIRED MEASURED IN SQUAREMETERS");
					System.out.print("\t\t\t\t\t\t\tWhat size is your Land Area: ");
					
					double Tree=input.nextDouble();
					int tree_distance=9;
					double Tree_Vegetable=Tree*1;
					System.out.println("\n\t\t\t\t\t\t\tThe Vegetables that can be Planted in your Vegetable Field is "+ Tree_Vegetable +" Vegetables and the distance required is "+ tree_distance + " foot.");
					
					break;
				case 5:
					System.out.println("\n\t\t\t\t\t\t\tYou've entered Perennial Vegetables: ");
					System.out.println("\n\t\t\t\t\t\t\tNOTE!! SIZE IS REQUIRED MEASURED IN SQUAREMETERS");
					System.out.print("\t\t\t\t\t\t\tWhat size is your Land Area: ");
					
					double Perennial=input.nextDouble();
					int perennial_distance=2;
					double perennial_Vegetable=Perennial*9;
					System.out.println("\n\t\t\t\t\t\t\tThe Vegetables that can be Planted in your Vegetable Field is "+ perennial_Vegetable +" Vegetables and the distance required is "+ perennial_distance + " foot.");
					break;
					default: 
					System.out.println("\n\t\t\t\t\t\t\tINCORRECT");
				
				}
				
			}

		//void method for Fruit_Field
			
	public static void  Fruit_Field()
			
			{
				Scanner input=new Scanner(System.in);
				System.out.println("\t\t\t\t\t\t\tNOTE!! SIZE IS REQUIRED MEASURED IN SQUAREMETERS");
				System.out.print("\t\t\t\t\t\t\tWhat size is your Land Area: ");
				
				double Fruit_land=input.nextDouble();
			
				final int distance=9;
				
				System.out.println("\n\t\t\t\t\t\t\tThe Fruits that can be Planted in your Fruit Field is "+ Fruit_Land_Size(Fruit_land) +" Fruit and the distance required is "+ distance + " foot.");
			}
			

		//return values for Fruit_Field
			
	public static double Fruit_Land_Size(double Fruit_land)
			{
		
				double	Fruit_Land_Size=Fruit_land*1;
				return Fruit_Land_Size;	
				
			}	
				
				
			
		
		// Void method for looping of Program
	public static void loop()
			{
		
				Scanner input=new Scanner(System.in);
		
				int repeat=0;
				while(repeat==0)
			{
				Type_Field();
			
				System.out.println("\n\n\t\t\t\t\t\t\t\t\tWould you like to try another choice? PRESS [1]\n\t\t\t\t\t\t\t\t\tIf you are done? PRESS [2] ");
				System.out.print("\t\t\t\t\t\t\t\t\tWhat is your decision: ");
				int decision=input.nextInt();
				if (decision==1) {repeat=0;for (int rows=0; rows<=20;rows++)
					System.out.print("===================");}
		
				if (decision==2) {repeat=1; 
				for (int rows=0; rows<=20;rows++)
				System.out.print("===================");
				System.out.println("\n\n\t\t\t\t\t\t\t\t\t\t  THANK YOU FOR USING ROOTS RUN DEEP\n\t\t\t\t\t\t\t\t\t\t    Until next time GOD BLESS!");
			}
		
				if (decision<0||decision>2) {repeat=1; System.out.println("\n\t\t\t\t\t\t\t\t\t\t\t\t ERROR!!!\n\t\t\t\t\t\t\t\t\t\t\tNOT VALID PROGRAM TERMINATED");
				for (int rows=0; rows<=20;rows++)
				System.out.print("===================");
			}	
			}
			}

	
	
	
	
	
	
}
