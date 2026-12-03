package Class_and_objects;

import java.util.Scanner;

public class Two_student {
	
	int roll_no;
	String Name;
	
	void getInfo() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your roll ");
		roll_no = sc.nextInt();
		System.out.println("Enter your Name");
		Name = sc.next();
		
		System.out.println("Your roll number is "+roll_no);
		System.out.println("Your name is "+Name);
	}

	public static void main(String[] args) {
		
		Two_student s1 = new Two_student(); 
			s1.getInfo();
			
		
		Two_student s2 = new Two_student();
			s2.getInfo();
		}
	}

