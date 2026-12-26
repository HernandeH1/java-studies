package estruturaRepetitiva;

import java.util.Locale;
import java.util.Scanner;

public class exercicios_parte3_1 
{
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) {
			int senha = sc.nextInt();
			while(senha != 2002) 
			{
				System.out.println("Senha Invalida");
				senha = sc.nextInt();
			}
		}
		
		System.out.println("Acesso Permitido"); 
	}
}

//----Anotacoes-----
//fica um loop sobre o meu erro.
//e dentro do while, ainda tenho mais uma chance de acertar
//isso ate eu digitar 2002, aí sai do loop e executa o próximo.