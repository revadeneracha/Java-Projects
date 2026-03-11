package ACTIVITY_2;
import java.util.Scanner;
class STUDENT_RECORD

{
	public static double  total   ;
	public static double  Score_Perf   ;
	public static double  Items_Perf   ;
	public static double  Score_RNC   ;
	public static double  Items_RNC   ;
	public static double  Score_Quizzes  ;
	public static double  Items_Quizzes   ;
	public static double   Score_Exam  ;
	public static double    Items_Exam ;
	public static double    RawScore ;
	public static double Performance;
	public static double Recitation;
	public static double Quiz;
	public static double Exam;
	public static String 	term;
	public static String    Condition ;
	public static String PASSED;
	public static String FAILED;		
	public void grade_INPUT()
	{
			
			Scanner input=new Scanner(System.in);
			
			System.out.println("\n\n\t\t\t\t\t\t\t\t "+term+" Scores ");
			
			System.out.print("\n\t\t\t\t\t\t\tEnter your score for Performance Output: ");
		    Score_Perf=input.nextDouble();
		    System.out.print("\n\t\t\t\t\t\t\tEnter the number of items of Performance Output: ");
		    Items_Perf=input.nextDouble();
		    System.out.print("\n\t\t\t\t\t\t\tEnter your score for Recitation/Class_Participation: ");
		    Score_RNC=input.nextDouble();
		    System.out.print("\n\t\t\t\t\t\t\tEnter the number of items of Recitation/Class_Participation: ");
		    Items_RNC=input.nextDouble();
		    System.out.print("\n\t\t\t\t\t\t\tEnter your score for Quizzes: ");
		    Score_Quizzes=input.nextDouble();
		    System.out.print("\n\t\t\t\t\t\t\tEnter the number of items of Quizzes: ");
		    Items_Quizzes=input.nextDouble();
		    System.out.print("\n\t\t\t\t\t\t\tEnter your score for Exam: ");
		    Score_Exam=input.nextDouble();
		    System.out.print("\n\t\t\t\t\t\t\tEnter the number of items of Exam: ");
		    Items_Exam=input.nextDouble();	


		    OUTPUT();
		    
		    
	}
		    
		  public void grade_COMPUTATION() {
			 
		  
		   
			Performance=((Score_Perf/Items_Perf)*40);
			Recitation=((Score_RNC/Items_RNC)*15);
			Quiz=((Score_Quizzes/Items_Quizzes)*15);
			Exam=((Score_Exam/Items_Exam)*30);
			total=Performance+Recitation+Quiz+Exam;
			RawScore=((total*100)*0.625+37.5);
			
			if(RawScore>=75) 
				Condition="PASSED";
			else Condition="FAILED";
		  }
		  
		  
		  public void OUTPUT() 
		  {
			System.out.println("\n\t\t\t\t\t\t\tHere's your" + term+" grade");
			System.out.println("\n\t\t\t\t\t\t\tYour Performance Score is "+Score_Perf+"/"+Items_Perf+"\n\t\t\t\t\t\t\t With a total of "+Performance);
			System.out.println("\n\t\t\t\t\t\t\tYour Recitation Score is "+Score_RNC+"/"+Items_RNC+"\n\t\t\t\t\t\t\t With a total of "+Recitation);	
			System.out.println("\n\t\t\t\t\t\t\tYour Quiz Score is "+Score_Quizzes+"/"+Items_Quizzes+"\n\t\t\t\t\t\t\t With a total of "+Quiz);
			System.out.println("\n\t\t\t\t\t\t\tYour Quiz Score is "+Score_Exam+"/"+Items_Exam+"\n\t\t\t\t\t\t\t With a total of "+Exam);
			
			if (Condition=="PASSED")
				System.out.println("\n\n\t\t\t\t\t\t\tCONGRATULATIONS YOU PASSED");
			else
				System.out.println("\n\n\t\t\t\t\t\t\tIM SORRY YOU FAILED WITH A TOTAL SCORE OF "+total+" DON'T LOSE HOPE PADAYON");
		  }
	

}
		

	