import java.util.Scanner;

public class number3 
{
	public static void main (String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int A, B, C, D;
		
		A = sc.nextInt();
		sc.nextLine();
		
		//Coloquei o nextLine porque a quebra de linha 
		//fica pendente na entrada padrao.
		
		B = sc.nextInt();
		sc.nextLine();
		
		C = sc.nextInt();
		sc.nextLine();
		
		D = sc.nextInt();
		sc.nextLine();
		
		int DIFERENCA = (A * B - C * D);
		System.out.println("DIFERENÇA = " + DIFERENCA);
		sc.close();
	}
}
