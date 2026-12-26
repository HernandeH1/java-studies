package Heranca;

public class Gerente extends Empregado{
	private String nomeGerencia;

	public Gerente() {
		
	}
	
	public Gerente(String nomeGerencia) {
		super();
		this.nomeGerencia = nomeGerencia;
	}

	public String getNomeGerencia() {
		return nomeGerencia;
	}

	public void setNomeGerencia(String nomeGerencia) {
		this.nomeGerencia = nomeGerencia;
	}
	
	@Override
	public String toString(){
		return "Nome: " + getNome()
		+ "\nIdade: " + getIdade()
		+ "\nMatricula " + getMatricula()
		+ "\nNome de Gerencia: " + getNomeGerencia()
		+"\nValor do Inss: " + valorInss();
	}
	
	
}
