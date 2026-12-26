package Heranca;

public class Program {
	public static void main(String[] args) {
		
		Peixe peixe = new Peixe();
		peixe.setNome("Nemo");
		peixe.setPeso(0.5);
		peixe.setTipoHabitat("Agua Salgada");
		
		Cachorro cachorro = new Cachorro();
		cachorro.setNome("Rex");
		cachorro.setPeso(15.0);
		cachorro.setRaca("Pastor Alemao");
		
		System.out.println("===Peixe=====");
		System.out.println(peixe);
		
		System.out.println("===Cachorro=====");
		System.out.println(cachorro);
		
	}
}
