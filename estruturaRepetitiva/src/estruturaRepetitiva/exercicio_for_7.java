package estruturaRepetitiva;

import java.util.Locale;
import java.util.Scanner;

public class exercicio_for_7 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) {
			int N = sc.nextInt();
			
			for(int i = 1; i <= N; i++) 
			{
					System.out.printf("%.0f %.0f %.0f", Math.pow(i, 1), Math.pow(i, 2), Math.pow(i, 3) );
					System.out.println();
			}
		}
	}
}
