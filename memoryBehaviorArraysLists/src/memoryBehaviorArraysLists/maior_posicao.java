package memoryBehaviorArraysLists;

import java.util.Locale;
import java.util.Scanner;

public class maior_posicao {
	private static Scanner c;
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		c = new Scanner(System.in);
		System.out.print("Quantos numeros vc vai digitar? ");
		int n = c.nextInt();
		int[] num = new int[n];
		

		for(int i = 0; i < n; i++) {
			System.out.print("Digite um numero: ");
			num[i] = c.nextInt();
		}
		double maior = num[0];
		double posicaomaior = 0;
		for(int i = 1; i < n; i++)
		{
			if(num[i] > maior) {
			maior  = num[i];
			posicaomaior = i;
		}
	}
		System.out.println("MAIOR VALOR = " + maior);
		System.out.println("POSICAO DO MAIOR VALOR = " + posicaomaior );
	}
}
