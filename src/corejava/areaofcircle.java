package corejava;

import java.util.Scanner;

public class areaofcircle {

	public static void main(String[] args) {
		
		int r;
		double pie = 3.14;
		double area;
		
		Scanner circle = new Scanner(System.in);
		
		System.out.println("Enter radius");
		r = circle.nextInt();
		
		
		area = 2*pie*r;
		
		System.out.println("The area of circle is "+area);
	}
}
