package PROJECT_MIDTERM;

import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.*;
import java.io.File;


//MAIN PROGRAM
public class PROJECT_MIDTERM {
	
	 static int wloop=1;
	 
	public static void main(String[]args)
	{
		//CREATING OBJECT NAME
		Determinants det = new Determinants();
		loops loop= new loops();
		 
		//WHILE LOOP 
		while(wloop==1)
		{
		String[] Option= {"DETERMINANT","BOTH DETERMINANT AND VARIABLE"};	
		int choose= JOptionPane.showOptionDialog(null,"What do you want to choose? ","OPTION",JOptionPane.PLAIN_MESSAGE,JOptionPane.QUESTION_MESSAGE, null, Option, Option[0]);
		if (choose==JOptionPane.CLOSED_OPTION)
		{
			
		}
		switch(choose)
		{
		case 0:
			det.Equation();
			det.determinant();
			loop.loop1();
		case 1:
			det.Equation();
			det.determinant();
			det.variable();
			loop.loop1();	
		}
			
	
		}
		
		
		
	}
	
	
	//void method for loop
	static class loops  
	{
		 int loop1()
		{
		//RETURN WLOOP = 1 TO CONTINUE LOOPING
			if (JOptionPane.showConfirmDialog(null," Do you wish to continue using CRAMER'S CALCULATOR? "," LOOP ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION)
			{
			return	wloop = 1;
			}
			
		//RETURN WLOOP = 0 TO BREAK THE LOOP
			else
			{
			JOptionPane.showMessageDialog(null,"THANKYOU FOR USING CRAMER'S CALCULATOR", " ",JOptionPane.PLAIN_MESSAGE);
			return	wloop = 0;
			}
		}
	}
	
		
}

//abstract class
abstract class firstEquation

{
	double Input_1firstterm;
	double Input_1secondterm;
	double Input_1thirdterm;
	double Input_1constant;
	double Input_2firstterm;
	double Input_2secondterm;
	double Input_2thirdterm;
	double Input_2constant;
	double Input_3firstterm;
	double Input_3secondterm;
	double Input_3thirdterm;
	double Input_3constant;
	double Determinant;
	double x1;
	double x2;
	double x3;
	
		//Void for Equation
		void Equation()
		{
			
			//To find the 1st Linear Equation
					JOptionPane.showMessageDialog(null,"THIS IS CRAMER'S CALCULATOR", "THE CRAMER'S RULE",JOptionPane.PLAIN_MESSAGE);
		 			JOptionPane.showMessageDialog(null,"Please input the 1st Linear Equation Correctly \n NOTE!! if there is a term consisting only variable just simply put 1 "," THE CRAMER'S RULE ",JOptionPane.INFORMATION_MESSAGE);
		 Input_1firstterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 1st term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input)"," 1st Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_1secondterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 2nd term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," 2nd Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_1thirdterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 3rd term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," 3rd Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_1constant=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the Constant term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," Constant ",JOptionPane.QUESTION_MESSAGE));
				
		 	// To find the 2nd Linear Equation
		 			JOptionPane.showMessageDialog(null,"Done Inputing the 1st Linear Equation\n Proceeding to 2nd Linear Equation \n NOTE!! if there is a term consisting only variable just simply put 1 "," THE CRAMER'S RULE ",JOptionPane.INFORMATION_MESSAGE);
					JOptionPane.showMessageDialog(null,"Please input the 2nd Linear Equation Correctly"," THE CRAMER'S RULE ",JOptionPane.INFORMATION_MESSAGE);
		 Input_2firstterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 1st term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," 1st Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_2secondterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 2nd term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," 2nd Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_2thirdterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 3rd term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," 3rd Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_2constant=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the Constant term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," Constant ",JOptionPane.QUESTION_MESSAGE));
					
		 	// To find the 3rd Linear Equation
		 			JOptionPane.showMessageDialog(null,"Done Inputing the 1st Linear Equation and 2nd Linear Equation \n Proceeding to 3rd Linear Equation \n NOTE!! if there is a term consisting only variable just simply put 1 "," THE CRAMER'S RULE ",JOptionPane.INFORMATION_MESSAGE);
					JOptionPane.showMessageDialog(null,"Please input the 3rd Linear Equation Correctly"," THE CRAMER'S RULE ",JOptionPane.INFORMATION_MESSAGE);
		 Input_3firstterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 1st term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," 1st Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_3secondterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 2nd term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," 2nd Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_3thirdterm=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 3rd term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," 3rd Term ",JOptionPane.QUESTION_MESSAGE));
		 Input_3constant=Double.parseDouble(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the Constant term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," Constant ",JOptionPane.QUESTION_MESSAGE));

		 
		 	// Output the Equations
		 JOptionPane.showMessageDialog(null," Here's Your First Equation:      "+Input_1firstterm+"x1 + "+Input_1secondterm+"x2 + "+Input_1thirdterm+"x3 + = "+Input_1constant+"\n Here's Your Second Equation: "+Input_2firstterm+"x1 + "+Input_2secondterm+"x2 + "+Input_2thirdterm+"x3 + = "+Input_2constant+"\n Here's Your Third Equation:     "+Input_3firstterm+"x1 + "+Input_3secondterm+"x2 + "+Input_3thirdterm+"x3 + = "+Input_3constant+" ", "CRAMER'S RULE",JOptionPane.PLAIN_MESSAGE);
		
		 	// Output the Equations in Matrix Form
		 JOptionPane.showMessageDialog(null,"        | "+Input_1firstterm+"  "+Input_1secondterm+"  "+Input_1thirdterm+" |\n  "+"D=\t\t | "+Input_2firstterm+"  "+Input_2secondterm+"  "+Input_2thirdterm+"  |\n "+"       | "+Input_3firstterm+"  "+Input_3secondterm+"  "+Input_3thirdterm+"  |  ", "CRAMER'S RULE",JOptionPane.PLAIN_MESSAGE);
}

}	
//class Determinant Override firstEquation (firstEquation Extended)
class Determinants extends firstEquation
{
	
	//void to get determinant
	void determinant()
	{
	
		JOptionPane.showMessageDialog(null, "Here is the Minor Matrix that will help us evaluate the Determinant (A1,A2,A3) ", "Cramer's Rule", JOptionPane.PLAIN_MESSAGE);;
		
		//COMPUTATION: Math class (used Math.round) To find the value of A1 that can be used to find the Determinant
		double a1 = Input_2secondterm*Input_3thirdterm-Input_3secondterm*Input_2thirdterm;
		float A1=(float)Math.round(a1*100);
		A1= A1/100;
		// Output the A1 in Matrix Form
		JOptionPane.showMessageDialog(null,"         | "+Input_2secondterm+"  "+Input_2thirdterm+" |\n  "+"A1=\t\t|              | = "+Input_2secondterm+"("+Input_3thirdterm+") - "+Input_2thirdterm+"("+Input_3secondterm+") = "+A1+"\n "+"        | "+Input_3secondterm+"  "+Input_3thirdterm+" |  ", "DETERMINANT 1",JOptionPane.PLAIN_MESSAGE);
	
		//COMPUTATION: Math class (used Math.round) To find the value of A2 that can be used to find the Determinant
		double a2 = Input_2firstterm*Input_3thirdterm-Input_2thirdterm*Input_3firstterm;
		float A2=(float)Math.round(a2*100);
		A2= A2/100;
		// Output the A2 in Matrix Form
		JOptionPane.showMessageDialog(null,"         | "+Input_2firstterm+"  "+Input_2thirdterm+" |\n  "+"A2=\t\t|               | = "+Input_2firstterm+"("+Input_3thirdterm+") - "+Input_2thirdterm+"("+Input_3firstterm+") = "+A2+"\n "+"        | "+Input_3firstterm+"  "+Input_3thirdterm+" |  ", "DETERMINANT 2",JOptionPane.PLAIN_MESSAGE);
	
		//COMPUTATION: Math class (used Math.round)To find the value of A3 that can be used to find the Determinant
		double a3 = Input_2firstterm*Input_3secondterm-Input_2secondterm*Input_3firstterm;
		float A3=(float)Math.round(a3*100);
		A3= A3/100;
		// Output the A3 in Matrix Form
		JOptionPane.showMessageDialog(null,"         | "+Input_2firstterm+"  "+Input_2secondterm+" |\n  "+"A3=\t\t|              | = "+Input_2firstterm+"("+Input_3secondterm+") - "+Input_2secondterm+"("+Input_3firstterm+") = "+A3+"\n "+"        | "+Input_3firstterm+"  "+Input_3secondterm+" |  ", "DETERMINANT 3 ",JOptionPane.PLAIN_MESSAGE);
	
		//To compute the Determinant
		JOptionPane.showMessageDialog(null, "These can be used to evaluate the Determinant ", "Cramer's Rule", JOptionPane.PLAIN_MESSAGE);
		Determinant = (Input_1firstterm*A1-Input_1secondterm*A2+Input_1thirdterm*A3);
		//output the computation of Determinant with answer
		JOptionPane.showMessageDialog(null," D = "+Input_1firstterm+"("+A1+") - "+Input_1secondterm+"("+A2+") + "+Input_1thirdterm+"("+A3+") ="+Determinant, "DETERMINANT",JOptionPane.PLAIN_MESSAGE);
	
	
	}
		// void to get the variables
		void variable()
	{
			//To get Variable x1
		 JOptionPane.showMessageDialog(null,"         | "+Input_1constant+"  "+Input_1secondterm+"  "+Input_1thirdterm+" |\n  "+"x1=\t\t | "+Input_2constant+"  "+Input_2secondterm+"  "+Input_2thirdterm+"  |\n "+"        | "+Input_3constant+"  "+Input_3secondterm+"  "+Input_3thirdterm+"  |  ", "GETTING VARIABLES",JOptionPane.PLAIN_MESSAGE);
		 x1= (Input_1constant*(Input_2secondterm*Input_3thirdterm-Input_2thirdterm*Input_3secondterm)-Input_1secondterm*(Input_2constant*Input_3thirdterm-Input_2thirdterm*Input_3constant)+Input_1thirdterm*(Input_2constant*Input_3secondterm-Input_2secondterm*Input_3constant))/Determinant;
		 JOptionPane.showMessageDialog(null,"" +x1 , "GETTING VARIABLES",JOptionPane.PLAIN_MESSAGE);
		 
		 //To get Variable x2
		 JOptionPane.showMessageDialog(null,"        | "+Input_1firstterm+"  "+Input_1constant+"  "+Input_1thirdterm+" |\n  "+"x2=\t\t | "+Input_2firstterm+"  "+Input_2constant+"  "+Input_2thirdterm+"  |\n "+"       | "+Input_3firstterm+"  "+Input_3constant+"  "+Input_3thirdterm+"  |  ", "GETTING VARIABLES",JOptionPane.PLAIN_MESSAGE);
		 x2= (Input_1firstterm*(Input_2constant*Input_3thirdterm-Input_2thirdterm*Input_3constant)-Input_1constant*(Input_2firstterm*Input_3thirdterm-Input_2thirdterm*Input_3firstterm)+Input_1thirdterm*(Input_2firstterm*Input_3constant-Input_2constant*Input_3firstterm))/Determinant;
		 JOptionPane.showMessageDialog(null,"" +x2 , "GETTING VARIABLES",JOptionPane.PLAIN_MESSAGE);
			
		 
		 //To get the Variable x3
		 JOptionPane.showMessageDialog(null,"         | "+Input_1firstterm+"  "+Input_1secondterm+"  "+Input_1constant+" |\n  "+"x3=\t\t | "+Input_2firstterm+"  "+Input_2secondterm+"  "+Input_2constant+"  |\n "+"        | "+Input_3firstterm+"  "+Input_3secondterm+"  "+Input_3constant+"  |  ", "GETTING VARIABLES",JOptionPane.PLAIN_MESSAGE);
		 x3= (Input_1firstterm*(Input_2secondterm*Input_3constant-Input_2constant*Input_3secondterm)-Input_1secondterm*(Input_2firstterm*Input_3constant-Input_2constant*Input_3firstterm)+Input_1constant*(Input_2firstterm*Input_3secondterm-Input_2secondterm*Input_3firstterm))/Determinant;
		 JOptionPane.showMessageDialog(null,"" +x3 , "GETTING VARIABLES",JOptionPane.PLAIN_MESSAGE);
		 checking();
	}
		
		//Void for Checking
		void checking()
		{
			
			//Condition if  want to proceed on checking
			if (JOptionPane.showConfirmDialog(null," Do you want to proceed on Checking? "," Checking ",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION)
			{
				
				//Checking of x1 
				double x1_checked= Input_1firstterm*x1+(Input_1secondterm*x2)+(Input_1thirdterm*x3);
				JOptionPane.showMessageDialog(null,"Here's Your First Equation:      "+Input_1firstterm+"x1 + "+Input_1secondterm+"x2 + "+Input_1thirdterm+"x3  = "+Input_1constant+"\nChecking: "+Input_1firstterm+"("+x1+") + "+Input_1secondterm+"("+x2+") + "+Input_1thirdterm+"("+x3+") = "+Input_1constant+" ", "CHECKING",JOptionPane.PLAIN_MESSAGE);
				JOptionPane.showMessageDialog(null,x1_checked+" = "+Input_1constant, "CHECKING",JOptionPane.PLAIN_MESSAGE);
				
				
				//Checking of x2
				double x2_checked= Input_2firstterm*x1+(Input_2secondterm*x2)+(Input_2thirdterm*x3);
				JOptionPane.showMessageDialog(null,"Here's Your Second Equation:      "+Input_2firstterm+"x1 + "+Input_2secondterm+"x2 + "+Input_2thirdterm+"x3  = "+Input_2constant+"\nChecking: "+Input_2firstterm+"("+x1+") + "+Input_2secondterm+"("+x2+") + "+Input_2thirdterm+"("+x3+") = "+Input_2constant+" ", "CHECKING",JOptionPane.PLAIN_MESSAGE);
				JOptionPane.showMessageDialog(null,x2_checked+" = "+Input_2constant, "CHECKING",JOptionPane.PLAIN_MESSAGE);
				
				
				//Checking of x3
				double x3_checked= Input_3firstterm*x1+(Input_3secondterm*x2)+(Input_3thirdterm*x3);
				JOptionPane.showMessageDialog(null,"Here's Your Third Equation:      "+Input_3firstterm+"x1 + "+Input_3secondterm+"x2 + "+Input_3thirdterm+"x3  = "+Input_3constant+"\nChecking: "+Input_3firstterm+"("+x1+") + "+Input_3secondterm+"("+x2+") + "+Input_3thirdterm+"("+x3+") = "+Input_3constant+" ", "CHECKING",JOptionPane.PLAIN_MESSAGE);
				JOptionPane.showMessageDialog(null,x3_checked+" = "+Input_3constant, "CHECKING",JOptionPane.PLAIN_MESSAGE);		
			
			}
			else
			{
				
			}
									
	}
		
	
}














	