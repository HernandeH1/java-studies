package Polimorfismo;

public class Zoologico {
	private Animal[] jaulas = new Animal[10];
	public Zoologico() {
		jaulas[0] = new Cachorro();
        jaulas[1] = new Cavalo();
        jaulas[2] = new Preguica();
	}
	public void passarPorTodasAsJaulas() {
		for(Animal animal : jaulas) {
			if(animal != null) {
				animal.emitirSom();
				animal.acao();
			}
		}
	}
}
