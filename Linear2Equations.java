package PROJECT_MIDTERM;

import javax.swing.JOptionPane;

public class Linear2Equations extends Linear1Equations {
	
	 Linear2Equations()
		{
			
			JOptionPane.showMessageDialog(null,"Please input the 1st Linear Equation Correctly"," THE CRAMER'S RULE ",JOptionPane.INFORMATION_MESSAGE);
			long Input_1firstterm=Long.parseLong(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 1st term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," THE CRAMER'S RULE ",JOptionPane.QUESTION_MESSAGE));
			long Input_1secondterm=Long.parseLong(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 2nd term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," THE CRAMER'S RULE ",JOptionPane.QUESTION_MESSAGE));
			long Input_1thirdterm=Long.parseLong(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the 3rd term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," THE CRAMER'S RULE ",JOptionPane.QUESTION_MESSAGE));
			long Input_1constant=Long.parseLong(JOptionPane.showInputDialog(null,"1st Term + 2nd Term + 3rd Term = Constant\nPlease input the Constant term of the given Linear equation\n(Do not include the \"x1,x2,x3\" on the input) "," THE CRAMER'S RULE ",JOptionPane.QUESTION_MESSAGE));

			JOptionPane.showMessageDialog(null,"Here's Your First Equation \n"+Input_1firstterm+"x1 + "+Input_1secondterm+"x2 + "+Input_1thirdterm+"x3 + = "+Input_1constant+" ");
			JOptionPane.showMessageDialog(null,"|"+Input_1firstterm+" "+Input_1secondterm+" "+Input_1thirdterm+ " |\n|");
		}
}
