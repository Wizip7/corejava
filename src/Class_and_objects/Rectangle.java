package Class_and_objects;
import java.util.Scanner;



public class Rectangle {
	int length;
	int breadth;
	
	void getDim() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length");
		length = sc.nextInt();
		System.out.println("Enter breadth");
		breadth = sc.nextInt();
		
		sc.close();
	}
	
	 int getArea() {
		 
		 int area = length*breadth;
		 
		 System.out.println("The area of rectangle is "+area);
		 
		 return area;
	 }
		public static void main(String[] args) {
			
			Rectangle rect = new Rectangle();
			
			rect.getDim();
			rect.getArea();
			
		}
		
		
		
		
		
		
		
	}
	
	
 
	

