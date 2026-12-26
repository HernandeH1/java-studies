package application;

public class boxing {
	public static void main(String[] args) {
		
		int x = 20;
		
		Integer obj = x; //wrapper class --> classes equivalentes a primitivos.
		// boxing e unboxing eh natural na linguagem.
		
		System.out.println(obj);
		int y = obj*2;
		System.out.println(y);
	}
}
