package estruturaRepetitiva;

import java.util.Scanner;

public class estrutura_while 
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		int soma = 0;
		if(x != 0)
		{
			soma += x;
			x = sc.nextInt();
		}
		System.out.println(soma);
		sc.close();
	}
}
//---WHILE: RECOMENDADO QUANDO NAO SE SABE O NMERO DE REPETIÇÕES.---
//--SE "V": EXECUTA E VOLTA.--
//--SE "F": PULA PRA FORA.--
//-O programa lê um numero.-
//-Olha a condição(x diferente de 0).-
//-Continua lendo caso seja verdadeiro.-
//-O contador soma vai incrementando os valores de x possíveis.-
