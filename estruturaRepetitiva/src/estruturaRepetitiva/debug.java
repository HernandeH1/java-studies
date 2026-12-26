	package estruturaRepetitiva;
	import java.util.Locale;
	import java.util.Scanner;
	public class debug 
	{
	public static void main(String[] args) 
	{
	Locale.setDefault(Locale.US);
	Scanner sc = new Scanner(System.in);
	
	double largura = sc.nextDouble();
	double comprimento = sc.nextDouble();
	double metroQuadrado = sc.nextDouble();
	
	double area = largura * comprimento;
	double preco = area * metroQuadrado;
	
	System.out.printf("AREA = %.2f%n", area);
	System.out.printf("PRECO = %.2f%n", preco);
	
	sc.close();
	}
	}
	
	//-----PASSO A PASSO REFERENTE AO DEGUB DE UM CÓDIGO------
	// Toggle Breakpoint.
	// Debug as ---> Java Application.
	// Switch.
	// Step over(F6).
	//Windows-->Perspective-->Open Perspective-->JAVA.