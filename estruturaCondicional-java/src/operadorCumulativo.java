import java.util.Locale;
import java.util.Scanner;

public class operadorCumulativo 
{
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int minutes = sc.nextInt();
		
		double conta = 50.0;
		if(minutes > 100) 
		{
			conta += 2*(minutes - 100);
			//operador cumulativo.
			// a+= b ---> a = a + b
			// a-= b ---> a = a -
			//[...] : e assim por diante, usando os demais operadores.
		}
		System.out.printf("Valor a pagar: R$ %.2f%n", conta);
		sc.close(); // não esquecer.
	}
}
