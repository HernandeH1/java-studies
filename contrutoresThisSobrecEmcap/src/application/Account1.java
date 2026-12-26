package application;

import java.util.Locale;
import java.util.Scanner;
import entities.ProductAccount1;

public class Account1 {
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		ProductAccount1 account;
		
		System.out.print("Enter account number: ");
		int number = sc.nextInt();
		System.out.println();
		System.out.print("Enter account holder: ");
		String holder = sc.nextLine();
		System.out.println();
		System.out.print("is there an initial deposite( y/n )? ");
		char response = sc.nextLine().charAt(0);
		
		if(response == 'y') {
			System.out.print("Enter initial deposite value: ");
			double initialDeposite = sc.nextDouble();
			account = new ProductAccount1(number, holder, initialDeposite);
		}
		else {
			account = new ProductAccount1(number, holder);
		}
		
		System.out.println();
		System.out.println("Account data: ");
		System.out.println(account);
		
		System.out.println();
		System.out.print("Enter a deposite value: ");
		double deposit = sc.nextDouble();
		System.out.println();
		account.deposit(deposit);
		System.out.print("Updated account data: ");
		System.out.println(account);
		System.out.println();
		System.out.print("Enter a withdraw value: ");
		double withdraw = sc.nextDouble();
		account.withdraw(withdraw);
		System.out.print("Updated account data: ");
		System.out.println(account);
		
		sc.close();
		
		
		
	}
}
