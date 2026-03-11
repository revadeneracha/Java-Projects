package LESSON7;

 import javax.swing.*;
 
public class JOptionPane_Class
{
	
	public static void main (String[]args)
	{
		
		new Pet();
		
	}
}

class Pet
{
	
	Pet()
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
