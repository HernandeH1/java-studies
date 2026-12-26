/*
 
tipo nome = (condicao) ? valor_se_Verdade : valor_se_Falso. 

  */
import java.util.Locale;
public class operadorTernario 
{
	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		double preco = 34.5;
		double desconto = (preco < 20.0) ? preco * 0.1 : preco * 0.05;
		System.out.println(desconto);
	}
}
