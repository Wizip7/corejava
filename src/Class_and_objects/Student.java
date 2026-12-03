package Class_and_objects;
import java.util.Scanner;

public class Student {
	
	int roll_no;
	String Name;
	
	void getinfo() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your roll_no");
		roll_no = sc.nextInt();
		System.out.println("Enter your name");
		Name = sc.next();
		System.out.println("Your roll number is "+roll_no);
		System.out.println("Your name is "+Name);
		sc.close();
	}
	
	public static void main(String[] args) {
		
		Student s1 = new Student();
		
		s1.getinfo();
		
		System.out.println(s1);
		
	}
	
	

}
