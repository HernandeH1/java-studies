package Polimorfismo;

public class Cavalo extends Animal {
public Cavalo() {
		
	}
	@Override
	public void emitirSom() {
		System.out.println("Relinchando!!");
	}
	@Override 
	public void acao() {
		System.out.println("Correndo como um cavalo .com.com.com.com...");
	}
}
