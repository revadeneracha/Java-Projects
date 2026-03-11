package QUIZ;

import java.util.Scanner;

public class REVADENERA_CHARLMICHAEL {

	public static void main (String[]args)
	{		
Scanner input = new Scanner(System.in);
		
		System.out.print("\nThis is a Perimeter and Area calculator for 6 types of Quadrilateral shapes");

		while (true) {
	        System.out.println("\n\nChoose a shape to calculate it's area and perimeter:");
	        System.out.println("\n\n1. Square");
	        System.out.println("2. Rectangle");
	        System.out.println("3. Parallelogram");
	        System.out.println("4. Trapezoid");
	        System.out.println("5. Rhombus");
	        System.out.print("6. Kite \n\nWhat is the number you pick: ");
	        int choice = input.nextInt();

	        switch (choice) {

	        	case 1:
	        	{     
	                System.out.println("You choose Square:\n");
	                
	                for (int i = 0; i < 5; i++)
	                {
	                    for (int j = 0; j < 5; j++)
	                    {
	                       
	                        if (i == 0 || i == 5 - 1 || j == 0 || j == 5 - 1) 
	                        {
	                        	
	                        	System.out.print("* ");
	                        } else {
	                           
	                        
	                        	System.out.print("  ");
	                        }
	                    }
	                    System.out.println();
	                }
	        	
	                {
	                	System.out.print("\nEnter the sidelength of square: ");
	 	                double sideLength_1 = input.nextDouble();

	 	              double area = (sideLength_1 * sideLength_1);
	 	               System.out.println("\nThe area of your Square is: " + area);
	 	               System.out.println("Solution: A = S^2");
	 	               System.out.println("          A = "+sideLength_1+"^2");
	 	               System.out.println("          A = "+sideLength_1+ "*" +sideLength_1);
	 	                System.out.println("          A = "+area);
	 	               
	 	               double perimeter = (4 * sideLength_1);
	 	               System.out.println("The perimeter of your Square is: " + perimeter);
	 	               System.out.println("Solution: P = 4 * S");
	 	               System.out.println("          P = 4 * "+sideLength_1);
	 	               System.out.println("          P = "+perimeter);	 	               
	                break;

	                }
	        	}
	        	case 2:
	        	{ 
	                System.out.println("You choose Rectangle:\n");
	                
	                for (int i = 0; i < 5; i++)
	                {
	                    for (int j = 0; j < 10; j++)
	                    {
	                       
	                        if (i == 0 || i == 5 - 1 || j == 0 || j == 10 - 1) 
	                        {
	                        	
	                        	System.out.print("* ");
	                        } else {
	                           
	                        
	                        	System.out.print("  ");
	                        }
	                    }
	                    System.out.println();
	                }
	        	
	                {
	                	System.out.print("\nEnter the length of Rectangle: ");
	 	                double sideLength_1 = input.nextDouble();
	 	                
	 	               System.out.print("\nEnter the width of Rectangle: ");
	 	                double sidewidth = input.nextDouble();

	 	                double area = (sideLength_1 * sidewidth);
	 	                System.out.println("\nThe area of your Rectangle is: " + area);
	 	                System.out.println("Solution: A = L * W");
	 	                System.out.println("          A = "+sideLength_1+ " * " +sidewidth);
	 	                System.out.println("          A = "+area);
	 	               
	 	               double perimeter = (2 * sidewidth + 2 * sideLength_1);
	 	                System.out.println("The perimeter of your Rectangle is: " + perimeter);          
	 	                System.out.println("Solution: P = L * 2 + W * 2");
	 	                System.out.println("          P = "+sideLength_1+" * 2 + "+sidewidth+" * 2");
	 	                System.out.println("          P = "+sideLength_1 * 2 + " + "+sidewidth * 2);
	 	                System.out.println("          P = "+perimeter);	 	 
	                break;

	                } 
	        	}    
	        	case 3:
	        	{ 
	        		System.out.println("You chose Parallelogram:\n");

	        	    for (int i = 0; i < 5; i++) {
	        	     
	        	        for (int j = 0; j < i; j++) {
	        	            System.out.print("  ");
	        	        }
	        	        	        	        for (int j = 0; j < 5; j++) 
{
	        	            if (i == 0 || i == 5 - 1 || j == 0 || j == 5 - 1) 
{
	        	                System.out.print("* ");
	        	          	  } 
else
 {
	        	               
	        	                System.out.print("  ");
	        	            }
	        	        }

	        	        System.out.println(); // Move to the next line after each row
	        	    }
	       
	        	    System.out.println("You choose Parallelogram:\n");

	        	    System.out.print("\nEnter the base length of the parallelogram: ");
	        	    double base = input.nextDouble();

	        	    System.out.print("\nEnter the height of the parallelogram: ");
	        	    double height = input.nextDouble();

	        	    double area = base * height;
	        	    System.out.println("\nThe area of your Parallelogram is: " + area);
	                System.out.println("Solution: A = B * H");
	                System.out.println("          A = "+base+ " * " +height);
	                System.out.println("          A = "+area);
	               
	        	    double perimeter = (2 * base + 2 * height);
	                System.out.println("The perimeter of your Rectangle is: " + perimeter);
	                System.out.println("Solution: P = B * 2 + H * 2");
	                System.out.println("          P = "+base+" * 2 + "+height+" * 2");
	                System.out.println("          P = "+base * 2 + " + "+height * 2);
	                System.out.println("          P = "+perimeter);
	        	    break;

	        	}
	        	    
	        	case 4:
	        	{
	        		 System.out.println("You choose Trapezoid:\n");
	        		 
	        		for (int rows=1; rows <=5; rows++)
	        		{
	        			for (int columns=15; columns >=rows; columns--)
	        	
	        				System.out.print(" ");
	        			
	        			for (int columns=0; columns <=rows; columns++)
	        				System.out.print("*");
	        			System.out.print("");
	        			
	        			for (int columns=-7; columns <=rows; columns++)
	        				System.out.print("*");
	        			
	        			System.out.println();
	                
	        		}
	        		
	        		System.out.print("\nEnter the length of the top base of the trapezoid: ");
 	                double top_base = input.nextDouble();
 	                
 	               System.out.print("\nEnter the length of the bottom base of the trapezoid: ");
	                double bottom_base = input.nextDouble();           
	               	                	                
 	               System.out.print("\nEnter the height: ");
 	                double height= input.nextDouble();
 	                
 	                double sum_of_bases= top_base+bottom_base;

 	               double area = ((sum_of_bases * height)/2);
	                System.out.println("\nThe area of your Trapezoid is: " + area);
	                System.out.println("Solution: A = Top Base + Bottom Base  * H / 2");
	                System.out.println("          A = "+top_base+ " + " +bottom_base+ " * " +height+ " / 2");
	                System.out.println("          A = "+sum_of_bases+ " * " +height+ " / 2");
	                System.out.println("          A = "+sum_of_bases * height+ " / 2");
	                System.out.println("          A = "+area);
	               
	               double perimeter = (top_base + bottom_base + height*2);
	                System.out.println("The perimeter of your Trapezoid is: " + perimeter +"\n");
	                System.out.println("Solution: P = Top Base + Bottom Base + H * 2");
	                System.out.println("          P = "+top_base+ " + " +bottom_base+" + "+height+" * 2");
	                System.out.println("          P = "+sum_of_bases+ " + "+height * 2);
	                System.out.println("          P = "+perimeter);
	        	
	        		break;

	        	}
	        
	        
	        		
	            case 5:
	            {	           	
            		System.out.println("You chose Rhombus:\n");

            		 //The height of the rhombus
            		for (int column = 0; column < 4; column++) {
                    //To move the asterisk horizontally
                        for (int space = 0; space < column; space++) {
                            System.out.print(" ");
                        }
                        //The length of the rhombus
                        for (int row = 0; row < 8; row++) {
                        	//To have space inside the rhombus
                        	 if (column == 0 || column == 4 - 1 || row == 0 || row == 8 - 1) {
                                 System.out.print("*");
                             } else {
                                 System.out.print(" ");
                             }
                         }
                        System.out.println(); //To move to the next column
            		}
            	//To choose if base or diagonal
            		System.out.print("\n What is the value of your rhombus: \n Enter 1 if base and 0 if diagonal:  ");
 	                int base = input.nextInt();
 	               
 	              
            		if(base>0)
            		{
            	System.out.print("\nEnter the baselength of rhombus: ");
	                double baseLength = input.nextDouble();
	                
	                System.out.print("Enter the height of rhombus: ");
                double height = input.nextDouble();

                //To print the area
	                double area = (baseLength * height);
	                System.out.println("\nThe area of your rhombus is: " + area);
	                
	                //To print the perimeter
	               double perimeter = (4 * baseLength);
	                System.out.println("The perimeter of your rhombus is: " + perimeter +"\n");
            		}
	                else
	                {
	                System.out.print("\nEnter the diagonal_a of rhombus: ");
	                double diagonal_a = input.nextDouble();
	                
	                System.out.print("Enter the diagonal_b of rhombus: ");
                double diagonal_b = input.nextDouble();
                
                //To print the area
	                double area = ((diagonal_a * diagonal_b)/2);
	                System.out.println("\nThe area of your rhombus is: " + area);
	                
	                //No perimeter because it can't be input the square root using diagonals
	                }
                	               

		            break;

	        }
	        
	            case 6:
        		{ 
                System.out.println("You choose Kite:\n");
                
                for (int i = 1; i <= 5; i++) {
                    for (int j = 1; j <= 5 - i; j++) {
                        System.out.print(" ");
                    }
                    System.out.print("*");
                    if (i > 1) {
                        for (int k = 1; k <= 2 * (i - 1) - 1; k++) {
                            System.out.print(" ");
                        }
                        System.out.print("*");
                    }
                    System.out.println();
                }
                
                for (int i = 5 - 1; i >= 1; i--) 
                {
                    for (int j = 1; j <= 5 - i; j++) 
                    {
                        System.out.print(" ");
                    }
                    System.out.print("*");
                    if (i > 1) {
                        for (int k = 1; k <= 2 * (i - 1) - 1; k++) {
                            System.out.print(" ");
                        }
                        System.out.print("*");
                    }
                    System.out.println();
                }
                
                
                {
                	System.out.print("\nWhat is the length top side of Kite: ");
 	                double topside_1 = input.nextDouble();
 	                
 	                
 	               System.out.print("\nWhat is the length  bot side of Kite: ");
 	                double botside_1 = input.nextDouble();
 	                

 	                double area = ((topside_1 * botside_1)/2);
 	                System.out.println("\nThe area of your Kite is: " + area);
 	                
 	               double perimeter = ((topside_1+ botside_1)*2);
 	                System.out.println("The perimeter of your Kite is: " + perimeter +"\n");
                
                break;
	            }
                
	        }
	            default:
	    	        System.out.println("\nInvalid choice. Pick again!");
		}
	        
	}
}

		
	}
	
		        
		    
		
		



