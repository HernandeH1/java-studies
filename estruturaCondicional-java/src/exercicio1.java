import java.util.Scanner;
//Control + Shift + O pra importar mais rápido.
public class exercicio1 
{
public static void main(String[] main) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um numero inteiro: ");
		int num = sc.nextInt();
		
		if(num % 2 == 0) {
			System.out.println("PAR");
		}
		else {
			System.out.println("IMPAR");
		}
		
		sc.close();
	}
}
