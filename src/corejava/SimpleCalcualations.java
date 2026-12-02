package corejava;

import java.util.Scanner;

public class SimpleCalcualations {

	public static void main(String[] args) {
		
		
		int a;
		int b;
		int sum;
		int subtraction;
		int division;
		int multiplication;
		
		Scanner calculator = new Scanner(System.in);
		
		
		System.out.println("Enter a number");
		a = calculator.nextInt();
		
		System.out.println("Enter second number");
		b = calculator.nextInt();
		
		 sum = a+b;
		 subtraction = a-b;
		 division = a/b;
		 multiplication = a*b;
		
		System.out.println("The sum of two numbers is "+sum);
		System.out.println("The subtraction of two numbers is"+subtraction);
		System.out.println("the division of two numbers is "+division);
		System.out.println("The multiplicaton of two numbers is "+multiplication);
	}
}
