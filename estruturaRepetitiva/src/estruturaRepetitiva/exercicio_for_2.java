package estruturaRepetitiva;

import java.util.Scanner;

public class exercicio_for_2 {
	public static void main(String[] args) 
	{
		try (Scanner sc = new Scanner(System.in)) {
			int N = sc.nextInt();
			int in = 0;
			int out = 0;
			
			for(int i = 0; i < N; i++) 
			{
				int x = sc.nextInt();
				if(x >= 10 && x <= 20) 
				{
					in = in + 1;
				}
				else 
				{
					out = out + 1;
				}
			}
			System.out.println(in + " in ");
			System.out.println(out + " out ");
		}
	}
	
}
