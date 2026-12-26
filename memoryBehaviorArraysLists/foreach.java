package application;

public class foreach
{
	public static void main(String[] args)
	{
		String[] vect = new String[] {"Maria", "Alex", "Bob"};
		
		for(int i = 0; i < vect.length; i++) {
			System.out.println(vect[i]);
		}
		
		System.out.println("-----------");
		
		
		for(String obj: vect) {  //-----> Percorrer coleções.
			//--> String: tipo.
			//--> obj: apelido.
			//--> vect: colecao.
			System.out.println(obj);
		}
	}
}
