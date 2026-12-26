package estruturaRepetitiva;

import java.util.Locale;
import java.util.Scanner;

public class exercicios_parte3_2 {
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) {
			int x = sc.nextInt();
			System.out.println();
			int y = sc.nextInt();
			while(x != 0 && y != 0) 
			{
			if(x > 0 && y > 0) 
			{
				System.out.println("primeiro");
			}
			else if(x < 0 && y > 0) 
			{
				System.out.println("segundo");
			}
			else if(x < 0 && y < 0) 
			{
				System.out.println("terceiro");
			}
			if(x > 0 && y < 0) 
			{
				System.out.println("quarto");
			}
			x = sc.nextInt();
			y = sc.nextInt();
}
		}
}
}
//------Anotacoes--------
// basicamente, basta sabermos os sinais de cada coordenada 
// de cada quadrante,
// e depois ficar igual um retardado fazendo if e else.
// aprendi que nao precisa de outra funcao pra enviar nada pra quem envia.
