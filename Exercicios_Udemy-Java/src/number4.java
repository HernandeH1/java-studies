import java.util.Locale;
import java.util.Scanner;

public class number4 
{
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		try (Scanner sc = new Scanner(System.in)) {
			int numberFuncionario;
			int horasTrabalhadas;
			double valor_por_Hora;
			
			numberFuncionario = sc.nextInt();
			sc.nextLine();
			horasTrabalhadas = sc.nextInt();
			sc.nextLine();
			valor_por_Hora = sc.nextDouble();
			sc.nextLine();
			
			double salario = ( horasTrabalhadas * valor_por_Hora );
			
			System.out.printf("NUMBER = %d%n", numberFuncionario); //podia ter usado o println, mas tudo certo!
			System.out.printf("SALARY = U$ %.2f", salario);
			
			sc.close();
		}
	}
}
