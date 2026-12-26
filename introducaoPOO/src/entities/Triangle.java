package entities; //Nome do pacote da classe.

public class Triangle 
// O prefixo "public" significa que os Atributos e Metodos podem ser uada em outros arquivos.
// Triangle eh o Nome da Classe.
{
	public double a;
	public double b;
	public double c;
	//|
	//|
	// -------->Sao todos os atributos da Classe "Triangle".
	
	
	public double area() 
	{
		double p = (a + b + c) / 2.0;
		return Math.sqrt(p * ( p - a ) * ( p - b ) * ( p - c ));
	}
	// Double é o tipo de dado que a função irá retornar.
		// Caso ela não retorne nada, dizemos que é "void".
		// "area" eh o nome do Método.
		// ()Lista de Parâmetros da função.
		// Corpo do Método.
		

}
