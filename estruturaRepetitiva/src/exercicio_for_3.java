import java.util.Locale;
import java.util.Scanner;

public class exercicio_for_3 {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		
		for (int i=0; i<n; i++) {
			
			double a = sc.nextDouble();
			double b = sc.nextDouble();
			double c = sc.nextDouble();

			double media = (a * 2.0 + b * 3.0 + c * 5.0) / 10.0;

			System.out.printf("%.1f%n", media);
		}
		
		sc.close();
	}
}
/*package estruturaRepetitiva;

import java.util.Locale;
import java.util.Scanner;

public class exercicio_for_3 {
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		for(int i = 0; i < N; i = i + 1) //i++, sem problemas.
		{
			float x1 = sc.nextFloat();
			float x2 = sc.nextFloat();
			float x3 = sc.nextFloat();
			
			float media_ponderada = ((2*x1 + 3*x2 + 5*x3) / 10); 
			System.out.printf("%.1f%n", media_ponderada);
		}
		sc.close();
	}
}
*/