package MICROPROCESSOR40;

import java.util.Scanner;

public class FactorialCalculator {
	    public static int factorial(int number) {
	        int result = 1;
	        for (int i = 2; i <= number; i++)
	            result *= i;
	        return result;
	    }

	    public static void main(String[] args) {
	    	 Scanner input = new Scanner(System.in);

	         System.out.print("Input a number you want to find the factorial: ");
	         int input_num = input.nextInt();
	        int output = factorial(input_num);
	        System.out.println("Factorial of " + input_num + " is " + output);
	    }
	} 








