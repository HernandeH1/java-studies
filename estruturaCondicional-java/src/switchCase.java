/*
 switch(expressao)
 {
  case valor1:
  	comando1;
  	comando2;
  	break;
  case valor2:
  	comando3;
  	comando4;
  	break;
  case valor3:
    comando5;
    comando6;
    break;
  default:
  	comando7;
  	comando8;
  	break;
 }
  */
import java.util.Locale;
import java.util.Scanner;

public class switchCase 
{
	public static void main(String[] args)
	{
		Locale.setDefault(Locale.US);
		try (Scanner nandin = new Scanner(System.in)) {
			int x = nandin.nextInt();
			String dia = "?";
			
			switch(x) 
			{
				case 1:
					dia = "domingo";
					break;
				case 2:
					dia = "segunda";
					break;
				case 3:
					dia = "terca";
					break;
				case 4:
					dia = "quarta";
					break;
				case 5:
					dia = "quinta";
					break;
				case 6:
					dia = "sexta";
					break;
				case 7:
					dia = "sabado";
					break;
				default:
					System.out.println("Para de molekagem, por favor!");
					break;
			}
			System.out.println("Dia da semana = "+ dia);
		}
	}
}