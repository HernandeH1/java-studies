import java.util.Scanner;

public class estruturaControleifelse {
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int horas;
		String nome;
		
		System.out.println("Quantas horas?"); //print básico.
		horas = sc.nextInt(); // entrada básica de dados.
		
		System.out.println("Qual o seu nome?");
		nome = sc.next();
		
		if(horas < 12) { //estrutura de controle.
			System.out.println("Bom dia, " + nome);
	    }
		else if(horas >=12 && horas <=18) //estrutura de controle.
		{
			System.out.println("Boa tarde, " + nome);
		}
		else { //estrutura de controle.
			System.out.println("Boa noite, "+ nome);
		}
		
		sc.close(); //não preciso mais fazer outra leitura de dados.
	}
}
