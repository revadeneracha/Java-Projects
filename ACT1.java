package ACT7;

import javax.swing.*;

public class ACT1 {

	public static void main (String[]args)
	{
		
		new Petselection();
		
	}
}

class Petselection
{
	
	Petselection()
	{
		
		Object[] pet= new Object[4];
		pet[0]="Dog";
		pet[1]="Cat";
		pet[2]="Bird";
		pet[3]="Fish";
	
		
		Object favorite=JOptionPane.showInputDialog(null, "Choose your Favorite pet:","Pet",JOptionPane.QUESTION_MESSAGE, null, pet, pet[0]);
	
		if (favorite!=null)
		
			JOptionPane.showMessageDialog(null,"Your favorite pet is a "+ favorite, "Info",JOptionPane.INFORMATION_MESSAGE);
		else
			JOptionPane.showMessageDialog(null,"You didn't make any selection", "Info",JOptionPane.ERROR_MESSAGE);
		
	}
	
}
