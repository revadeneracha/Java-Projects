package LESSON7;
import javax.swing.*;
public class ACT12 {
		
		public static void main (String[]args)
		{
			
			new Petselection();
			
		}
	}

	class Petselection
	{
		
		Petselection()
		{
			
			Object[] pet= {"Dog","Cat","Bird","Fish"};
			
			Object firstselection="Dog";
			
			Object favorite=JOptionPane.showInputDialog(null, "Choose your Favorite pet:","Pet",JOptionPane.QUESTION_MESSAGE, null, pet, firstselection);
			
			if (favorite !=null)
			{
				JOptionPane.showMessageDialog(null,"Your favorite pet is a "+ favorite, "Info",JOptionPane.INFORMATION_MESSAGE);	
			}
		}
		
	}


