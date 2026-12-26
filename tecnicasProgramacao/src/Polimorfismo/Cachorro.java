package Polimorfismo;

public class Cachorro extends Animal{

	public Cachorro() {
		
	}
	@Override
	public void emitirSom() {
		System.out.println("AU Au AU!!!!!!");
		
	}

	@Override
	public void acao() {
		System.out.println("Correndo como um cachorro...");
	}

}
