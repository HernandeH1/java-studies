package application;

import java.util.Locale;
import java.util.Scanner;

import util.CurrencyConverter;

public class dolar {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("What is the dollar price? ");
			double d = sc.nextDouble();
			System.out.print("How many dollars will be bought? ");
			double quantity = sc.nextDouble();
			System.out.printf("Amount to be paid on Reais: %.2f%n", CurrencyConverter.amount(d, quantity) );
		}
	}
}
