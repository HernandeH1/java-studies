package estruturaRepetitiva;

import java.util.Locale;
import java.util.Scanner;
public class exercicio_for_4 {
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int N = sc.nextInt();
		float resultado = 0;
		for(int i = 0; i < N; i++) 
		{
			float x1 = sc.nextFloat();
			float x2 = sc.nextFloat();
			
			if(x2 != 0) {
				resultado = x1 / x2;
				System.out.printf("%.1f%n", resultado);
			}
			else 
			{
				System.out.println("divisao impossivel");
			}

		}
		sc.close();
	}
}
