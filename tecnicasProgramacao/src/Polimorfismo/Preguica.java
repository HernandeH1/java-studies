package Polimorfismo;

public class Preguica extends Animal{
public Preguica() {
		
	}
	@Override
	public void emitirSom() {
		System.out.println("Som de preguica");
	}
	@Override
	public void acao() {
		System.out.println("Subindo em arvore");
	}
}
