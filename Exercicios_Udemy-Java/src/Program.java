import java.util.Scanner;

public class Program 
{
	public static void main (String[] args) 
	{
		try (Scanner sc = new Scanner(System.in)) {
			int A;
			int B;
			
			A = sc.nextInt();
			sc.nextLine();
			B = sc.nextInt();
			
			int C = A + B;
			System.out.println("Soma = " + C);
			sc.close();
		}
		
	}
}
