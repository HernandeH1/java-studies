import java.util.Locale;
import java.util.Scanner;

public class Main 
{
	public static void main (String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		double R;
		R = sc.nextDouble();
		sc.nextLine();
		
		double pi = 3.14159;
		double area = pi*(Math.pow(R, 2));
		Locale.setDefault(Locale.US);
		System.out.printf("A = %.4f%n", area); //f para double
		sc.close(); // nao esquecer
						
	}
}
