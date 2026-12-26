package memoryBehaviorArraysLists;

import java.util.Locale;
import java.util.Scanner;

public class soma_vetores 
{
	private static Scanner c;
	public static void main(String[] args)
	{
		Locale.setDefault(Locale.US);
		c = new Scanner(System.in);
		System.out.print("Quantos valores vai ter cada vetor? ");
		int n = c.nextInt();
		int[] vectA = new int[n];
		int[] vectB = new int[n];
		int[] vectC = new int[n];
			System.out.println("Digite os valores do vetor A:");
			for(int i = 0; i < n; i++)
			{
				vectA[i] = c.nextInt();
			}
			System.out.println("Digite os valores do vetor B:");
			for(int i = 0; i < n; i++) 
			{
				vectB[i] = c.nextInt();
			}
			
			System.out.println("VETOR RESULTANTE");
			for(int i = 0; i < n; i++)
			{
			vectC[i] = vectA[i] + vectB[i];
			System.out.printf("%s\n",vectC[i]);
			}
			c.close();
	}
}
