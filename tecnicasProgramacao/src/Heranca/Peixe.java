package Heranca;

public class Peixe extends Animal {
	private String tipoHabitat;
	
	public Peixe() { 
		
	}

	public Peixe(String tipoHabitat) {
		super();
		this.tipoHabitat = tipoHabitat;
	}

	public String getTipoHabitat() {
		return tipoHabitat;
	}

	public void setTipoHabitat(String tipoHabitat) {
		this.tipoHabitat = tipoHabitat;
	}
	@Override
	public String toString() {
		 return "Nome: " + getNome()
		 +"\nPeso: " + getPeso()
		 +"\nHabitat: " + tipoHabitat;
		 
	}
	
}
