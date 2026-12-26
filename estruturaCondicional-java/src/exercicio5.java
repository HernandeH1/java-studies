import java.util.Scanner;
//Caso eu não use o Locale... , eu ainda posso colocar numero com ponto.
//Mas o resultado vai ter uma vírgula.
public class exercicio5
{
	public static void main(String[] args)
	{

		Scanner sc = new Scanner(System.in);
		
		int codigo;
		int quantidade;
		double total;
		System.out.println("Digite o Codigo do Item: ");
		codigo = sc.nextInt();
		
		System.out.println("Digite a Quantidade deste Item: ");
		quantidade = sc.nextInt();
		
		if(codigo == 1) {
			total = 4.00 * quantidade;
		}
		else if(codigo == 2) {
			total = 4.50 * quantidade;
		}
		else if(codigo == 3) {
			total = 5.00 * quantidade;
		}
		else if(codigo == 4) {
			total = 2.00 * quantidade;
		}
		else {
			total = 1.50 * quantidade;
		}
		
		System.out.printf("TOTAL: R$ %.2f%n", total);
		sc.close();
	}
}
