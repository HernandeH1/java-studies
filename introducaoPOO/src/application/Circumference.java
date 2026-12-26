package application;

import java.util.Locale;
import java.util.Scanner;
import util.Calculator;

public class Circumference {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) {
			
			System.out.print("Enter Radius: ");
			double radius = sc.nextDouble();
			
			double c = Calculator.circumference(radius);
			double v = Calculator.volume(radius);
			
			System.out.printf("Circumference: %.2f%n", c);
			System.out.printf("Volume: %.2f%n", v);
			System.out.printf("PI value: %.2f%n", Calculator.PI);
		}
		
	}
}
	// If you put static members on the secondary program, you don't need to instance the Class
	// Calculator on the primary program, just go to variables c and v and add the name of the Class
	//before the methods.
