package STRINGCLASS;
import java.util.Scanner;
public class ACTIVITY10 {
	
		
			public static void main(String[]args) 
	{
				Input input=new Input();
				displaytop();
				input.Questions();
		
				
		
	}
			//FOR DISPLAY
			  public static void displaytop()

				{
				  System.out.println("\n\t\t\t\t\t\t\t\t\t\tCPE05: OBJECT ORIENTED PROGRAMMING ");
					System.out.println("\n\t\t\t\t\t\t\t\t\t\t   Activity 10: STRINGCLASS\n");
					for (int rows=0; rows<=20;rows++)
						System.out.print("================");
						System.out.println("/n");
						System.out.println("\n\t\t\t\t\t\t\t\t\t\t      ||SECURITY CHECK|| ");
						System.out.println("\n\t\t\t\t\t\t    GOOD DAY!! WE WILL ASK YOU 5 QUESTIONS ABOUT YOUR PERSONAL INFORMATION TO PROCEED ON YOUR ACCOUNT ");
				
				}
			
			
}
class questions 
{
	String[]Questions= {"WHAT IS YOUR FIRST NAME? ,	WHAT IS YOUR BIRTHYEAR , WHAT IS YOUR CHILDHOOD DOG NAME? , WHAT IS YOUR SHOE SIZE? , WHO IS THE ONE WHO GIVE YOU HOPE?  "};
	
}
//class for inputs
 class Input
{
		String Fname="CHARL";
		int	   Birthyear=2003;
		String Dname="Siba";
		int	   SSize=43;
		String Givehope="God";

		
		 public static void displaybottom()
		  {
		  System.out.println("\n\t\t\t\t\t\t\t\t\t\t      ||CONGRATULATIONS SECURITY ALREADY CHECKED||\n\t\t\t\t\t\t\t\t\t\t ||SORRY FOR INCONVINIENCE YOU MAY PROCEED THANKSS|| ");
			for (int rows=0; rows<=20;rows++)
					System.out.print("================");
		  }
		
		//Questions
	public void Questions()
	{
		
		for (int i=0; i<4;i++)
		{
			Scanner input=new Scanner (System.in);
			System.out.println("\n\t\t\t\t\t\t\t\tHere is your First Question");
			System.out.print("\n\t\t\t\t\t\t\t\tWHAT IS YOUR FIRST NAME? ");
			String Ansname=input.next();
				boolean verifyname=	Ansname.equalsIgnoreCase(Fname);
				if (verifyname==true)
					{
					 i=4;
					 Question2();
					}			
				else 
				{
					System.out.println("\n\t\t\t\t\t\t\t\tIncorect answer, You have "+(2-i)+" Attemp/s Left.");
				}
				if (i==2)
				{
					i=4;
					System.out.println("\n\t\t\t\t\t\t\t\tProgram Terminated");
					return;
				}
		}					
		}
	//Question 2
	
	public void Question2()
	{
		
		for (int i=0; i<4;i++)
		{
			Scanner input=new Scanner (System.in);
			System.out.println("\n\t\t\t\t\t\t\t\tHere is your Second Question");
			System.out.print("\n\t\t\t\t\t\t\t\tWHAT IS YOUR BIRTHYEAR? ");
			int Ansbirthyear=input.nextInt();
				boolean verifyyear=	Ansbirthyear==Birthyear;
				if (verifyyear==true)
				{
					 i=4;
					 Question3();
				}
				else 
				{
					System.out.println("\n\t\t\t\t\t\t\t\tIncorect answer, You have "+(2-i)+" Attemp/s Left.");
				}
				if (i==2)
				{
					i=4;
					System.out.println("\n\t\t\t\t\t\t\t\tProgram Terminated");
					return;
				}
		}					
		}
	
	//Question 3
	public void Question3()
	{
		
		for (int i=0; i<4;i++)
		{
			Scanner input=new Scanner (System.in);
			System.out.println("\n\t\t\t\t\t\t\t\tHere is your Third Question");
			System.out.print("\n\t\t\t\t\t\t\t\tWHAT IS YOUR CHILDHOOD DOG NAME? ");
			String AnsDname=input.next();
				boolean verifyname=	AnsDname.equalsIgnoreCase(Dname);
				if (verifyname==true)
				{
					 i=4;
					 Question4();
				}
				else 
				{
					System.out.println("\n\t\t\t\t\t\t\t\tIncorect answer, You have "+(2-i)+" Attemp/s Left.");
				}
				if (i==2)
				{
					i=4;
					System.out.println("\n\t\t\t\t\t\t\t\tProgram Terminated");
				return;
				}
		}					
		}
	//Question 4
	
		public void Question4()
		{
			
			for (int i=0; i<4;i++)
			{
				Scanner input=new Scanner (System.in);
				System.out.println("\n\t\t\t\t\t\t\t\tHere is your Fourth Question");
				System.out.print("\n\t\t\t\t\t\t\t\tWHAT IS YOUR SHOE SIZE? ");
				int AnsSSize=input.nextInt();
					boolean verifyyear=	AnsSSize==SSize;
					if (verifyyear==true)
					{
						 i=4;
						 Question5();
					}
					else 
					{
						System.out.println("\n\t\t\t\t\t\t\t\tIncorect answer, You have "+(2-i)+" Attemp/s Left.");
					}
					if (i==2)
					{
						i=4;
						System.out.println("\n\t\t\t\t\t\t\t\tProgram Terminated");
						return;
					}
			}					
			}
		
		//Question 5
		public void Question5()
		{
			
			for (int i=0; i<4;i++)
			{
				Scanner input=new Scanner (System.in);
				System.out.println("\n\t\t\t\t\t\t\t\tHere is your Fifth Question");
				System.out.print("\n\t\t\t\t\t\t\t\tWHO IS THE ONE WHO GIVE YOU HOPE? ");
				String AnsGivehope=input.next();
					boolean verifyname=	AnsGivehope.equalsIgnoreCase(Givehope);
					if (verifyname==true)
					{
						i=4;
						displaybottom();
					}
					else 
					{
						System.out.println("\n\t\t\t\t\t\t\t\tIncorect answer, You have "+(2-i)+" Attemp/s Left.");
					}
					if (i==2)
					{
						i=4;
						System.out.println("\n\t\t\t\t\t\t\t\tProgram Terminated");
						return;
					}
			}	
			
				
			}
		
				
	
}


		
		
		





