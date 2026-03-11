package LESSON6;
import java.io.File;
import java.util.Scanner;
import java.io.PrintWriter;

public class I_O_read {
	
	public static void main (String[]args) throws Exception 
	{
		
		File file= new File("C:\\Users\\USER\\Desktop\\FOR PROGRAMMING\\SAMPLE\\stuff1.txt");
		File file1= new File("C:\\Users\\USER\\Desktop\\FOR PROGRAMMING\\SAMPLE\\stuff2.txt");
		
		Scanner scan = new Scanner (file);
		scan.useDelimiter("//");
		PrintWriter output = new PrintWriter(file1);
		
		while (scan.hasNext())	
		{
			String Word=scan.next();
			
			
			output.println(Word+" ");
			
		}	
			
	
				scan.close();
		output.close();
		
		
		
		
	}

}
