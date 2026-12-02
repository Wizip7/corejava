package corejava;

import java.util.Scanner;

public class nameandage {
	
	public static void main(String[] args) {
		
		String name;
		int age;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your name");
		name = sc.next();
		
		System.out.println("Enter your age");
		age = sc.nextInt();
		
		System.out.println("Your name is "+name);
		System.out.println("Your age is "+age);
		
		

				
	}

}
