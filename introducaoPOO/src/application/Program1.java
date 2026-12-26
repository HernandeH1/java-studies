package application;

import java.util.Locale;
import java.util.Scanner;
import entities.Product1;

public class Program1 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) 
		{
			Product1 product1 = new Product1();
			
			System.out.println("Enter rectangle widht and height: ");
			product1.width = sc.nextDouble();
			product1.height = sc.nextDouble();
			
			System.out.println(product1);
			sc.close();
			
			
			//----PODERIA TER FEITO DA SEGUINTE FORMA-----
			//	System.out.printf("AREA = %.2f%n", product1.area()); 
			//  System.out.printf("PERIMETER  = %.2f%n", product1.perimeter()); 
			//  System.out.printf("DIAGONAL  = %.2f%n", product1.diagonal()); 
			//  sc.close(); 
			
		}
		
	}
}
