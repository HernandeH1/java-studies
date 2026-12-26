package application;

import java.util.Scanner;

public class Negative 
{
	private static Scanner c;
	public static void main(String[] args) 
	{
		c = new Scanner(System.in);
		System.out.print("Quantos numeros voce vai digitar? ");
		int N = c.nextInt();
		int[] num = new int[N];
		if(N <= 10) 
		{
			for(int i = 0; i < N; i++) 
			{
				System.out.print("Digite um numero: ");
				num[i] = c.nextInt();
			}
		
		}
		System.out.println("NUMEROS NEGATIVOS:");
		for(int i = 0; i < N; i++)
		{
			if(num[i] < 0) {
				System.out.println(num[i]);
			}
		}
		c.close();
	}
}
