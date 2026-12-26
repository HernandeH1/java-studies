package application;

import java.util.Locale;
import java.util.Scanner;

import entities.ProductAccount;

public class Account 
{
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		ProductAccount account;
		
		System.out.print("Enter account number: ");
		int number = sc.nextInt();
		System.out.print("Enter account holder: ");
		sc.nextLine();
		String holder = sc.nextLine();
		System.out.print("Is there an initial deposit (y/n)? ");
		char response = sc.next().charAt(0);
		
		if(response == 'y') {
			System.out.print("Enter initial deposit value: ");
			double initialDeposit = sc.nextDouble();
			account = new ProductAccount(number, holder, initialDeposit);
		}
		else{
			account = new ProductAccount(number, holder);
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
