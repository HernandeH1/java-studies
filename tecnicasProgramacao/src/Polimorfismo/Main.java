package Polimorfismo;

public class Main {
	public static void main(String[] args) {
		Animal c = new Cachorro();
		Animal v = new Cavalo();
		Animal p = new Preguica();
		
		c.emitirSom();
		v.emitirSom();
		p.emitirSom();
	}
}
