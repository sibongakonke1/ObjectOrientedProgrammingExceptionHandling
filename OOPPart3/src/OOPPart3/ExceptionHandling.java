package OOPPart3;

import java.util.Scanner;

public class ExceptionHandling {
	
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Please enter the the first number: ");
		int number1=scan.nextInt();
		System.out.println("Please enter the the second number: ");
		int number2=scan.nextInt();	
		
		try {
			double quotient=number1/number2;
			System.out.println("The result of dividing 2 numbers is "+quotient );			
			} 
		
		catch(ArithmeticException e){
			System.out.println("Cannot divide by zero");
		}
		
		
		
		catch(Exception e) {
			System.out.println("Something went Wrong");			
		}
		
		
		
		finally {
			System.out.println("Exception handing ha been completed");
			
		}
		
	}

}
