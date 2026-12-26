package memoryBehaviorArraysLists;

import java.util.Locale;
import java.util.Scanner;

public class soma_vetor 
{
	private static Scanner c;
	public static void main(String[] args) {
		c = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		System.out.print("Quantos numeros voce vai digitar? ");
		int n = c.nextInt();
		
		double[] num = new double[n];
		
		for(int i = 0; i < n; i++) 
		{
			System.out.print("Digite um numero: ");
			num[i] = c.nextDouble();
		}
		
		c.nextLine();
		
		System.out.print("VALORES = ");
		for(int i = 0; i < n; i++) 
		{
			System.out.printf("%.2f ", num[i]);
		}
		double soma = 0.0;
		for(int i = 0; i < n; i++) 
		{
			soma += num[i];
		}
		c.nextLine();
		System.out.printf("SOMA = %.2f%n", soma);
		
		double avg = soma / n;
		System.out.printf("MEDIA = %.2f%n" , avg);
	}
}
