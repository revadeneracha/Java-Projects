package GUI_BASICS;
import java.awt.*;
import javax.swing.*;
public class ACTIVITY_13 {

		public static void main(String[]args)
		{
			
			
			JFrame frame = new JFrame();
			
			frame.setLayout(new FlowLayout(FlowLayout.LEFT,30,30));
			
			frame.setTitle("Frames and it's Components");
			frame.setSize(300,150);
			frame.setLocationRelativeTo(null);
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			
			frame.add(new JLabel("Last Name"));
			frame.add(new JTextField(15));
			frame.add(new JLabel("First Name"));
			frame.add(new JTextField(20));
			frame.add(new JLabel("Middle Name"));
			frame.add(new JTextField(10));
			
			frame.setVisible(true);
			
			
			
			
			
			
			
		}
	
	
	
}


