package application;

import java.util.Scanner;

import entities.Product;

public class Program {
	private static Scanner c;

	public static void main(String[] args) {
		c = new Scanner(System.in);
		int n = c.nextInt();
		Product[] vect = new Product[n];
		
		for(int i = 0; i < vect.length; i++) {
			c.nextLine();
			String name = c.nextLine();
			double price = c.nextDouble();
			vect[i]= new Product(name, price);
		}
		double sum = 0.0;

		for(int i = 0; i < vect.length; i++) {
			sum += vect[i].getPrice();
		}
		double avg = sum / n;
		System.out.printf("AVERAGE PRICE = %.2f%n", avg);
	}
}
