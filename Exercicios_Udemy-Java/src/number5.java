import java.util.Locale;
import java.util.Scanner;

public class number5 
{
	private static int cod_one;
	private static int cod_two;

	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
			int numPecas_one;
			double valorPeca_one;
			
			int numPecas_two;
			double valorPeca_two;
			
			//posso colocar variaveis do mesmo tipo na mesma linha
			//justamente pra deixar o codigo mais facil de se ler
			
			setCod_one(sc.nextInt());
			sc.nextLine();
			numPecas_one = sc.nextInt();
			sc.nextLine();
			valorPeca_one = sc.nextDouble();
			sc.nextLine();
			
			setCod_two(sc.nextInt());
			sc.nextLine();
			numPecas_two = sc.nextInt();
			sc.nextLine();
			valorPeca_two = sc.nextDouble();
			sc.nextLine();
			
			double valorPagar = (numPecas_one * valorPeca_one + numPecas_two * valorPeca_two );
			
			System.out.printf("VALOR A PAGAR : R$ %.2f", valorPagar);
			
			sc.close();
			
		

	}

	public static int getCod_one() {
		return cod_one;
	}

	public static void setCod_one(int cod_one) {
		number5.cod_one = cod_one;
	}

	public static int getCod_two() {
		return cod_two;
	}

	public static void setCod_two(int cod_two) {
		number5.cod_two = cod_two;
	}
}
