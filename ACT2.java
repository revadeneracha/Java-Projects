package ACT7;

import javax.swing.*;

public class ACT2
{

	public static void main (String[]args)
	{
		
		new Policeradargun();
		
	}
	
}

class Policeradargun
{
	

	Policeradargun()
	{
			
	
					if (JOptionPane.showConfirmDialog(null, "Did the car speed Exceeded Above 54 kph? ","Overspeeding",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION)
						{	
					int Input_Speed =Integer.parseInt(JOptionPane.showInputDialog(null,"Enter The AutoMobileSpeed ","Measured Speed on Radargun",JOptionPane.QUESTION_MESSAGE));
					
					if 	(Input_Speed<=54)
					{
						JOptionPane.showMessageDialog(null,"The vehicle is Speeding at "+ Input_Speed +"kph\n No Penalty", "No Penalty",JOptionPane.INFORMATION_MESSAGE);
					}
					else
					{
					
						
					if 	(Input_Speed>=55&&Input_Speed<=60)
					{
						JOptionPane.showMessageDialog(null,"The vehicle is OverSpeeding at "+ Input_Speed +"kph\n Your Penalty Fee is 200PHP ", "Penalty",JOptionPane.WARNING_MESSAGE);
					}
					
					else
					{
					{
					if 	(Input_Speed>=61&&Input_Speed<=70)
					{
						JOptionPane.showMessageDialog(null,"The vehicle is OverSpeeding at "+ Input_Speed +"kph\n Your Penalty Fee is 250PHP ", "Penalty",JOptionPane.WARNING_MESSAGE);
					}
					
					else
					{
						
					if 	(Input_Speed>=71&&Input_Speed<=80)
					{
						JOptionPane.showMessageDialog(null,"The vehicle is OverSpeeding at "+ Input_Speed +"kph\n Your Penalty Fee is 300PHP ", "Penalty",JOptionPane.WARNING_MESSAGE);
					}
					else
					{
						
					if (Input_Speed>=81)
					{
						JOptionPane.showMessageDialog(null,"The vehicle is OverSpeeding at "+ Input_Speed +"kph", "Penalty",JOptionPane.WARNING_MESSAGE);
						JOptionPane.showMessageDialog(null,"Your vehicle needs to be impound Immediately \n And you are Arrested for Exceeding the OverSpeeding Limit", "Penalty",JOptionPane.WARNING_MESSAGE);
					}
					
					
					}
					}
					}
					}
					}
				}

				else
				{
					JOptionPane.showMessageDialog(null,"The vehicle is Speeding below 54 kph\n No Penalty", "No Penalty",JOptionPane.INFORMATION_MESSAGE);
				}
				}

		}
		
	
	

