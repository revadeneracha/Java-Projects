package STRINGCLASS;
import java.util.Scanner;
public class ACTIVITY10_ARRAY {
		
	
			
				public static void main(String[]args) 
		{
					checking dis=new checking();
					
					displaytop();
					dis.validation();
					displaybottom();
			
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

				  public static void displaybottom()

					{
					  System.out.println("\n\t\t\t\t\t\t\t\t\t\t      ||CONGRATULATIONS SECURITY ALREADY CHECKED||\n\t\t\t\t\t\t\t\t\t\t ||SORRY FOR INCONVINIENCE YOU MAY PROCEED THANKSS|| ");
						
					for (int rows=0; rows<=20;rows++)
							System.out.print("================");	
					}
				
	}
	class info
	{
		String[]Questions= {"WHAT IS YOUR FIRST NAME? ,	WHAT IS YOUR BIRTHYEAR , WHAT IS YOUR CHILDHOOD DOG NAME? , WHAT IS YOUR SHOE SIZE? , WHO IS THE ONE WHO GIVE YOU HOPE?  "};
		String[]Answers= {"Charl , 2003 , Siba , 43 , God"};
	
	
	class checking
	 {
			 Scanner input=new Scanner(System.in);
			public void validation()
		{
		 	System.out.println("Here is your Question");
			for (int n=0;n<5;n++)
			{
				String []Ans=new String[5];
				for (int i=0; i<5; i++)
				{
				System.out.print(Questions[n]);
					Ans[n]=input.next();
					boolean verifyanswer=Ans[n].equalsIgnoreCase(Answers[n]);
					if (verifyanswer==true) i=4;			
					else 
					{
						System.out.println("Incorect answer, You have "+(2-i)+" Attemp/s Left.");
					}
					if (i==2)
					{
						i=4;
						return;
					}
			}					
			}
			
	}
	}
	}
	 