package ACTIVITY_2;
import java.util.Scanner;
public class MAIN_PROGRAM {
	
	
	public static void main (String[]args)
		
{	
		Scanner input=new Scanner(System.in);

		System.out.println("\n\t\t\t\t\t\t\tWhat term do tou want? ");
		System.out.println("\n\t\t\t\t\t\t\t\t1. PRELIMS: ");
		System.out.println("\t\t\t\t\t\t\t\t2. MIDTERMS: ");
		System.out.println("\t\t\t\t\t\t\t\t3. FINALS: ");
		System.out.println("\t\t\t\t\t\t\t\t4. PRELIMS,MIDTERMS,FINALS: ");
		System.out.print("\n\n\t\t\t\t\t\t\tPLEASE INPUT YOUR CHOICE: ");
		int choice=input.nextInt();
	
		
		switch(choice)
		{
		case 1:
			STUDENT_RECORD PRELIMS=new STUDENT_RECORD();
			PRELIMS.term="PRELIMS";
			PRELIMS.grade_INPUT();
			PRELIMS.grade_COMPUTATION();
			PRELIMS.OUTPUT();
		break;
		
		case 2:
		
		STUDENT_RECORD MIDTERMS=new STUDENT_RECORD();
		MIDTERMS.term="MIDTERMS";
		MIDTERMS.grade_INPUT();
	
		break;
		
		
		case 3:
		
		STUDENT_RECORD FINALS=new STUDENT_RECORD();
		FINALS.term="FINALS";
		FINALS.grade_INPUT();
		
		
		case 4:
			STUDENT_RECORD ALL_P=new STUDENT_RECORD();
			ALL_P.term="PRELIMS";
			ALL_P.grade_INPUT();
			
			
			STUDENT_RECORD ALL_M=new STUDENT_RECORD();
			ALL_M.term="MIDTERMS";
			ALL_M.grade_INPUT();
			
		
			STUDENT_RECORD ALL_F=new STUDENT_RECORD();
			ALL_F.term="FINALS";
			ALL_F.grade_INPUT();
			
		
		break;
		
		
		default:
			System.out.println("INVALID INPUT PROGRAM TERMINATED!!");
			
		}
		
		

}
	

}