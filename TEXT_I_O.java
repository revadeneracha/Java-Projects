package LESSON6;
import java.io.File;
public class TEXT_I_O {
	
	
	public static void main (String[]args) 
	{
		
		
		File file = new File ("C:\\Users\\USER\\Downloads");
		System.out.println("Does is exist? "+ file.exists());
		System.out.println("Can it be read? " + file.canRead());
		System.out.println("Can it be written? " + file.canWrite());
		System.out.println("Is it a directory? " + file.isDirectory());
		System.out.println("Is it a file? " + file.isFile());
		System.out.println("Is it Absolute? " + file.isAbsolute());
		System.out.println("Is it Hidden? " + file.isHidden());
		System.out.println("What is its absolute path? "+ file.getAbsolutePath());
		System.out.println("What is its name? "+ file.getName());
		System.out.println("Last modified on " + new java.util.Date(file.lastModified()));
		System.out.println("What is its length "+ file.length()+"bytes");
		
		
		
		
	}

}
