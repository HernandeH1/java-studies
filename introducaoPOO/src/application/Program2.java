package application;

import java.util.Locale;
import java.util.Scanner;
import entities.Product2;

public class Program2 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) {
			
			Product2 product2 = new Product2();
			
			System.out.print("Name: ");
			product2.name = sc.nextLine();
			
			System.out.print("Gross Salary: ");
			product2.grossSalary = sc.nextDouble();
			
			System.out.print("Tax: ");
			product2.tax = sc.nextDouble();
			
			System.out.println();
			System.out.println("Employee: " + product2);
			System.out.println();
			
			System.out.print("Which percentage to increase salary? ");
			product2.percentage = sc.nextDouble();
			product2.increaseSalary(product2.percentage);
			
			System.out.println();
			System.out.println("Updated data: " + product2);		
			
			
			sc.close();
		}
	}
}
