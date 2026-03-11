package PROJECTOUTPUT;

import java.util.Scanner;

public class PROJECTOUTPUT {

	public static void main (String[]args) 
{
		Scanner input = new Scanner(System.in);
		
		System.out.print("\nThis is a Perimeter and Area calculator for 6 types of Quadrilateral shapes");
		
		//This while statement is for the looping of the program
		while (true) {
	        System.out.println("\n\nChoose a shape to calculate it's area and perimeter:");
	        System.out.println("\n\n1. Square");
	        System.out.println("2. Rectangle");
	        System.out.println("3. Parallelogram");
	        System.out.println("4. Trapezoid");
	        System.out.println("5. Rhombus");
	        System.out.print("6. Kite \n\nWhat is the number you pick: ");
	        int choice = input.nextInt();

	        // This is for the choice to proceed which is the chosen shape
	        switch (choice) {
	        	// This is for Square
	        	case 1:
	        	{     
	                System.out.println("You choose Square:\n");
	                
	                for (int comlumn = 0; comlumn < 10; comlumn++)
	                {
	                    for (int row = 0; row < 10; row++)
	                    {
	                       
	                        if (comlumn == 0 || comlumn == 10 - 1 || row == 0 || row == 10 - 1) 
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
	        	// This is for Rectangle
	        	case 2:
	        	{ 
	                System.out.println("You choose Rectangle:\n");
	             // This is for the height of the rectangle
	                for (int column = 0; column < 5; column++)
	                {
	                	// This is for the length of the rectangle
	                    for (int row = 0; row < 10; row++)
	                    {
	                    	//Space for the middle of rectangle shape
	                        if (column == 0 || column == 5 - 1 || row == 0 || row == 10 - 1) 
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
	        	// This is for Parallelogram
	        	case 3:
	        	{
	        		System.out.println("You chose Parallelogram:\n");
	        	    for (int column = 0; column < 5; column++)
	        	    {
	        	        for (int row = 0; row < column; row++)
	        	        {
	        	            System.out.print("  ");
	        	        }
	        	        for (int row = 0; row < 10; row++)
	        	        {
	        	            if (column == 0 || column== 5 - 1 || row == 0 || row == 10 - 1)
	        	            {
	        	                System.out.print("* ");
	        	            }
	        	            else
	        	            {
	        	                System.out.print("  ");
	        	            }
	        	        }
                    
	        	        System.out.println();
	        	    }
	      
	        	    System.out.println("You chose Parallelogram:\n");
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
	        	// This is for Trapezoid    
	        	case 4:
	        	{
	        		 System.out.println("You choose Trapezoid:\n");
	        		// This is for the height of the trapezoid
	        		for (int column=1; column <=5; column++)
	        		{
	        			//This is for the length of rows of the trapezoid
	        			for (int row=15; row >= column; row--)
	        	
	        				System.out.print(" ");
	        			// To print the shape of the Trapezoid
	        			for (int row=0; row <=column; row++)
	        				System.out.print("*");
	        			System.out.print("");
	        			
	        			for (int row=-7; row <=column; row++)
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
	        
	        
	        	// This is for Rhombus
	            case 5:
	            {	           	
	            		System.out.println("You chose Rhombus:\n");

	            		 //The height of the rhombus
	            		for (int column = 0; column < 8; column++) {
	                    //To move the asterisk horizontally
	                        for (int space = 0; space < column; space++) {
	                            System.out.print(" ");
	                        }
	                        //The length of the rhombus
	                        for (int row = 0; row < 16; row++) {
	                        	//To have space inside the rhombus
	                        	 if (column == 0 || column == 8 - 1 || row == 0 || row == 16 - 1) {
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
 	                
 	                System.out.print("Enter the heigh of rhombus: ");
	                double height = input.nextDouble();

	                //To print the area
 	                double area = (baseLength * height);
 	                System.out.println("\nThe area of your rhombus is: " + area);
 	                System.out.println("Solution: A = baseLength * height");
	                System.out.println("          A = "+baseLength+ " * " +height);
	                System.out.println("          A = "+area);

 	                
 	                //To print the perimeter
 	               double perimeter = (4 * baseLength);
 	                System.out.println("The perimeter of your rhombus is: " + perimeter +"\n");
	                System.out.println("Solution: P = 4 * baseLength");
	                System.out.println("          P = 4 * " + baseLength);
	                System.out.println("          P = "+perimeter);
	            		}
 	                else
 	                {
 	                System.out.print("\nEnter the diagonal_a of rhombus: ");
 	                double diagonal_1 = input.nextDouble();
 	                
 	                System.out.print("Enter the diagonal_b of rhombus: ");
	                double diagonal_2 = input.nextDouble();
	                
	                //To print the area
 	                double area = ((diagonal_1 * diagonal_2)/2);
 	                System.out.println("\nThe area of your rhombus is: " + area);
 	                System.out.println("Solution: A = (diagonal_1 * diagonal_2)/2");
	                System.out.println("          A = ("+diagonal_1+ " * " +diagonal_2 + ")/2");
	                System.out.println("          A = ("+ diagonal_1 * diagonal_2 +")/2");
	                System.out.println("          A = "+area);
 	                
 	                //No perimeter because it can't be input the square root using diagonals
 	                }
	                	               
	            break;
	        }
	            // This is for Kite
	            case 6:
        		{ 
                System.out.println("\nYou choose Kite:\n");
                
              //The height of the upper left part of kite
                for (int column = 1; column <= 5; column++) 
                {
                	//The length of rows of the upper part of kite
                    for (int row = 1; row <= 10 - column; row++) 
                    {
                        System.out.print("  "); //space inside the the kite
                    }
                    System.out.print("*");
                    if (column > 1) 
                    {
                    	//The height of the upper right part of kite
                        for (int k = 1; k <= 2 * (column - 1) - 1; k++) 
                        {
                            System.out.print("  ");
                        }
                        System.out.print(" *");
                    }
                    System.out.println();
                }
                
              //The height of the lower left part of kite
                for (int column = 9 - 1 ; column >= 1; column--) 
                {
                	//The length of rows of the lower part of kite
                	//To start in bigger to lower
                    for (int reverse_row = 1; reverse_row <= 19 - column; reverse_row++) 
                    {
                        System.out.print(" ");
                    }
                    System.out.print("*");
                    if (column > 1) 
                    {
                    	 //The height of the lower right part of kite
                        for (int space = 1; space <= 2 * (column - 1) - 1; space++) 
                        {
                            System.out.print(" "); //Space inside
                        }
                        System.out.print("*");
                    }
                    System.out.println();
                }
              
                //To choose if base or diagonal
        		System.out.print("\n What is the value of your Kite: \n Enter 1 if side and 0 if diagonal:  ");
	                int side = input.nextInt();
	               
	              //To choose if side or diagonal
        		if(side>0)
  
                {
                	System.out.print("\nWhat is the length top side of Kite: ");
 	                double topside_1 = input.nextDouble();
 	                
 	                
 	                System.out.print("What is the length  bot side of Kite: ");
 	                double botside_1 = input.nextDouble();
 	                
 	                //To print the area
 	                double area = ((topside_1 * botside_1)/2);
 	                System.out.println("\nThe area of your Kite is: " + area);
 	                System.out.println("Solution: A = (topside_1 * botside_1)/2");
	                System.out.println("          A = ("+topside_1 + " * " + botside_1 +")/2");
	                System.out.println("          A = ("+topside_1 * botside_1 +")/2");
	                System.out.println("          A = "+area);
 	                
 	                
 	                //To print the perimeter
 	                double perimeter = ((topside_1+ botside_1)*2);
 	                System.out.println("\nThe perimeter of your Kite is: " + perimeter);
	                System.out.println("Solution: P = (topside_1+ botside_1)*2");
	                System.out.println("          P = (" + topside_1 + "+" + botside_1 +")*2");
	                System.out.println("          P = (" + topside_1 + botside_1 +")*2");
	                System.out.println("          P = "+perimeter);
 	                
 	                
 	                
                }
 	                else
 	                { 	
 	                	System.out.print("\nWhat is the diagonal 1 side of Kite: ");
 	                double diagonal_1 = input.nextDouble();
 	                
 	                
 	                System.out.print("\nWhat is the diagonal 2 side of Kite: ");
 	                double diagonal_2 = input.nextDouble();
 	                
 	                //To print the area
 	                double area = (1/2 * diagonal_1 * diagonal_2);
 	                System.out.println("\nThe area of your Kite is: " + area);
 	                System.out.println("Solution: A = 1/2 * diagonal_1 * diagonal_2");
	                System.out.println("          A = " + "1/2 * "+diagonal_1+ " * " +diagonal_2);
	                System.out.println("          A = " + "1/2 * " + diagonal_1 * diagonal_2 );
	                System.out.println("          A = " + 0.5 * diagonal_1 * diagonal_2);
 	                
 	                
                break;
	            }
                
	        }
        		break;	
        		
	            default:
	    	        System.out.println("\nInvalid choice. Pick again!");
	        }
	        System.out.println("____________________________________________________");
		}
	}
}
	        

