package estruturaRepetitiva;

import java.util.Locale;
import java.util.Scanner;

public class exercicios_parte3_3 
{
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) {
			int alcool = 0;
			int gasolina = 0;
			int diesel = 0;
			
			int tipo = sc.nextInt();
			
			while(tipo != 4) //A condicao era: tinha que ser diferente de 4
			{				// Senao, se for 4, o while cai fora e fala: Muito Obrigado.
							// Aqui, ngm se importa em resposta se nao tiver nesse intervalo.
				
				if(tipo == 1) 
				{
					alcool = alcool + 1;
				}
				if(tipo == 2) 
				{
					gasolina = gasolina + 1;
				}
				if(tipo == 3) 
				{
					diesel = diesel + 1;
				}
				
			}
			System.out.println("MUITO OBRIGADO");
			System.out.println("Alcool: " + alcool);
			System.out.println("Gasolina: " + gasolina);
			System.out.println("Diesel: " + diesel);
		}
	}
}
