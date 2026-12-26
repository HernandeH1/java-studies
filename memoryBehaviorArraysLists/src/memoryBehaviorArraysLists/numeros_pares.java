package memoryBehaviorArraysLists;

import java.util.Locale;
import java.util.Scanner;

public class numeros_pares {
	private static Scanner c;
 public static void main(String[] args) {
	 Locale.setDefault(Locale.US);
	 c = new Scanner(System.in);
	 System.out.print("Quantos numeros vc vai digitar? ");
	 int n = c.nextInt();
	 int[] num= new int[n];
	 int nnumpares = 0;
	 
	 for(int i = 0; i < n; i++) {
		 System.out.print("Digite um numero: "); 
		 num[i] = c.nextInt();
	 }
	 System.out.println("\nNUMEROS PARES:");
	 for(int i =0; i < n; i++) {
		 if(num[i] % 2 == 0) {
			 System.out.printf("%s ", num[i]);
			 nnumpares++;
		 }
	 }
	 System.out.println("\nQUANTIDADE DE PARES = " + nnumpares );
	 
	 
 }
}
